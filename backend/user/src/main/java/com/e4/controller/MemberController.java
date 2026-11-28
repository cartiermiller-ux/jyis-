package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.alibaba.fastjson.JSONObject;
import com.e4.constant.SysConstant;
import com.e4.entity.AppConfig;
import com.e4.entity.Member;
import com.e4.entity.MemberLoginLog;
import com.e4.event.MemberEvent;
import com.e4.service.AppConfigService;
import com.e4.service.LocaleMessageSourceService;
import com.e4.service.MemberLoginLogService;
import com.e4.utils.*;
import com.e4.service.MemberService;
import jakarta.annotation.Resource;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.scheduling.annotation.Async;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.freemarker.FreeMarkerTemplateUtils;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;
import freemarker.template.Configuration;
import freemarker.template.Template;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

@RestController
@Slf4j
public class MemberController extends BaseController {
    @PostMapping("/updateAvatar")
    public MessageResult updateAvatar(HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            MessageResult messageResult = MessageResult.success();
            Long uid = StpUtil.getLoginIdAsLong();
            Member member = this.memberService.findOne(uid);
            String  avatar= request.getParameter("avatar");
            if (StringUtils.isNotBlank(avatar)) {
                member.setAvatar(avatar);
            }
            this.memberService.updateById(member);

            return messageResult;
        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }
    @PostMapping("/updateNickname")
    public MessageResult updateNickname(HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            MessageResult messageResult = MessageResult.success();
            Long uid = StpUtil.getLoginIdAsLong();
            Member member = this.memberService.findOne(uid);
            String  nickname= request.getParameter("nickname");

            nickname=getString(nickname);

            if (StringUtils.isNotBlank(nickname)) {
                member.setNickname(nickname);
            }
            this.memberService.updateById(member);

            return messageResult;
        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }
    //修改密码
    @PostMapping("/updatePwd")
    public MessageResult updatePwd(HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            MessageResult messageResult = MessageResult.success();
            Long uid = StpUtil.getLoginIdAsLong();
            Member member = this.memberService.findOne(uid);
            String  code= request.getParameter("code");
            String  newpwd= request.getParameter("newpwd");
            String  lang= request.getParameter("lang");
            if (StringUtils.isNotBlank(code)) {
                try {
                    String email=member.getEmail();
                    ValueOperations valueOperations = redisTemplate.opsForValue();
                    String dbPwd= member.getPassword();
                    Object redisCode = valueOperations.get(SysConstant.EMAIL_REG_CODE_PREFIX + email);
                    if (!code.toString().equals(redisCode)) {
                        if ("zh".equals(lang)||"hk".equals(lang)) {
                            return error("驗證碼錯誤");
                        }
                        else if ("en".equals(lang)) {
                            return error("Verification code error");
                        }

                    } else {
                        valueOperations.getOperations().delete(SysConstant.EMAIL_REG_CODE_PREFIX + email);
                    }

                    if (redisCode.equals(code)) {
                        newpwd=getString(newpwd);

                        newpwd= Md5.md5Digest(newpwd);
                        member.setPassword(newpwd);
                        this.memberService.updateById(member);
                    }else {
                        if ("zh".equals(lang)) {
                            return MessageResult.error(500, "原密码错误");
                        }else {
                            return MessageResult.error(500, "Original password incorrect");
                        }
                    }

                }catch (Exception e) {
                    e.printStackTrace();
                }
            }
            this.memberService.updateById(member);

            return messageResult;
        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }
    @PostMapping("/updatePayPwd")
    public MessageResult updatePayPwd(HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            MessageResult messageResult = MessageResult.success();
            Long uid = StpUtil.getLoginIdAsLong();
            Member member = this.memberService.findOne(uid);
            String  jyPassword= request.getParameter("jyPassword");
            if (StringUtils.isNotBlank(jyPassword)) {
                jyPassword=getString(jyPassword);
                member.setJyPassword(jyPassword);
            }
            this.memberService.updateById(member);

            return messageResult;
        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }

    @Resource
    private AppConfigService appConfigService;
    //获取在线客服
    @GetMapping("/getCS")
    public MessageResult getCS(HttpServletRequest request) {

        AppConfig appConfig = this.appConfigService.findOne(1L);
        String cs = appConfig.getValue();

        MessageResult messageResult = MessageResult.success();
        messageResult.setData(cs);
        return messageResult;
    }

    @Resource
    private MemberEvent memberEvent;

    @PostMapping("/doReg")
    public MessageResult doReg(HttpServletRequest request) {
        ValueOperations valueOperations = redisTemplate.opsForValue();
        String code = request.getParameter("code");
        String email = request.getParameter("email");
        if (StringUtils.isNotBlank(email)) {
            email=getString(email);
            email= email.trim();
        }
        if (StringUtils.isNotBlank(code)) {
            code= code.trim();
        }

        Object redisCode = valueOperations.get(SysConstant.EMAIL_REG_CODE_PREFIX + email);
        if (code == null) {
            return error(localeMessageSourceService.getMessage("VERIFICATION_CODE_NOT_EXISTS"));
        }

        if (!code.toString().equals(redisCode)) {
            return error(localeMessageSourceService.getMessage("VERIFICATION_CODE_INCORRECT"));
        } else {
            valueOperations.getOperations().delete(SysConstant.EMAIL_REG_CODE_PREFIX + email);
        }

        Member member = new Member();
        String password = request.getParameter("password");
        if (StringUtils.isNotBlank(password)) {
            try {
                password=getString(password);
                password = Md5.md5Digest(password);
            } catch (Exception e) {
                e.printStackTrace();
            }
            member.setPassword(password);
        }
        //
        String familyName = request.getParameter("familyName");
        if (StringUtils.isNotBlank(familyName)) {
            familyName=getString(familyName);
            member.setFamilyName(familyName);
        }
        String givenName = request.getParameter("givenName");
        if (StringUtils.isNotBlank(givenName)) {

            givenName=getString(givenName);

            member.setGivenName(givenName);
        }
        String country = request.getParameter("country");
        if (StringUtils.isNotBlank(country)) {

            country=getString(country);

            member.setCountry(country);
        }
        String accountType = request.getParameter("accountType");
        if (StringUtils.isNotBlank(accountType)) {

            accountType=getString(accountType);

            member.setAccountType(accountType);
        }
        String postalcode = request.getParameter("postalcode");
        if (StringUtils.isNotBlank(postalcode)) {

            postalcode=getString(postalcode);

            member.setPostalcode(postalcode);
        }
        String income = request.getParameter("income");
        if (StringUtils.isNotBlank(income)) {
            income=getString(income);
            member.setIncome(income);
        }
        String job = request.getParameter("job");
        if (StringUtils.isNotBlank(job)) {
            job=getString(job);
            member.setJob(job);
        }

        String netassets = request.getParameter("netassets");
        if (StringUtils.isNotBlank(netassets)) {
            member.setNetassets(netassets);
        }
        String tranType = request.getParameter("tranType");
        if (StringUtils.isNotBlank(tranType)) {
            member.setTranType(tranType);
        }
        String currency = request.getParameter("currency");
        if (StringUtils.isNotBlank(currency)) {
            member.setCurrency(currency);
        }

        String reference = request.getParameter("reference");
        if (StringUtils.isNotBlank(reference)) {
            member.setReference(reference);
        }
        String idType = request.getParameter("idType");
        if (StringUtils.isNotBlank(idType)) {
            member.setIdType(idType);
        }

        if (StringUtils.isNotBlank(email)) {
            member.setEmail(email);
            Member member1 = this.memberService.findByEmail(email);
            if (member1 != null) {
                return MessageResult.error(502, "Email already exists");
            }
        }
        //文件上传
        String idcardNo = request.getParameter("idcardNo");
        if (StringUtils.isNotBlank(idcardNo)) {
            member.setIdcardNo(idcardNo);
        } else {
            member.setIdcardNo("");
        }
        String birthday = "";
        String year = request.getParameter("year");
        String month = request.getParameter("month");
        if (StringUtils.isNotBlank(month)) {
            if (month.length() == 1) {
                month = "0" + month;
            }
        }
        String day = request.getParameter("day");
        if (StringUtils.isNotBlank(day)) {
            if (day.length() == 1) {
                day = "0" + day;
            }
        }
        birthday = year + "-" + month + day;
        member.setBirthday(birthday);
        String sex = request.getParameter("sex");
        if (StringUtils.isNotBlank(sex)) {
            member.setSex(sex);
        }
        String fileA = request.getParameter("fileA");
        if (StringUtils.isNotBlank(fileA)) {
            member.setFileA(fileA);
        }

        String fileB = request.getParameter("fileB");
        if (StringUtils.isNotBlank(fileB)) {

            member.setFileB(fileB);
        }

        String fileC = request.getParameter("fileC");
        if (StringUtils.isNotBlank(fileC)) {
            member.setFileC(fileC);
        }


        String fileD = request.getParameter("fileD");
        if (StringUtils.isNotBlank(fileD)) {
            member.setFileD(fileD);
        }

        String address = request.getParameter("address");
        if (StringUtils.isNotBlank(address)) {
            member.setAddress(address);
        } else {
            member.setAddress("");
        }

        member.setTransactionStatus(0);//正常用户

        member.setC2cMerchant(0);
        member.setFutureTrader(0);
        member.setForexTrader(0);
        member.setTotalProfitLoss(BigDecimal.ZERO);

        member.setRegistrationTime(LocalDateTime.now());

        Long id = this.memberService.saveMember(member);
        try {
            //String promotionCode = GeneratorUtil.getPromotionCode(id);
            String promotionCode=InviteCodeGenerator.generate(id);
            this.memberService.updatePromotionCode(promotionCode, id);
        } catch (Exception e) {
            e.printStackTrace();
        }

        JSONObject ret = new JSONObject();
        ret.put("memberId", id);
        try {
            memberEvent.onRegisterSuccess(member);
        } catch (Exception e) {
            e.printStackTrace();
        }

        MessageResult messageResult = MessageResult.success();
        messageResult.setData(ret);
        return messageResult;
    }

    @Resource
    private MemberService memberService;

    @Resource
    private MemberLoginLogService memberLoginLogService;

    @GetMapping("/hasSetPayPwd")
    public MessageResult hasSetPayPwd(HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            MessageResult messageResult = MessageResult.success();
            Long uid = StpUtil.getLoginIdAsLong();
            Member member = this.memberService.findOne(uid);
            String payPwd = member.getJyPassword();
            if (StringUtils.isNotBlank(payPwd)) {
                messageResult.setData("hasSetPayPwd");
            }else {
                messageResult.setData("notSetPayPwd");
            }
            return messageResult;
        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }

    @GetMapping("/getUserInfo")
    public MessageResult getUserInfo(HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            Long uid = StpUtil.getLoginIdAsLong();
            Member member = this.memberService.findOne(uid);
            BigDecimal balance = member.getBalance();
            if (balance == null) {
                member.setBalance(new BigDecimal(0));
            }
            MessageResult messageResult = MessageResult.success();
            messageResult.setData(member);
            return messageResult;

        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }

    @PostMapping("/checkLogin")
    public MessageResult checkLogin(HttpServletRequest request) {
        MessageResult messageResult = MessageResult.success();
        if (StpUtil.isLogin()) {
            messageResult.setData("hasLogin");
        } else {
            messageResult.setData("notLogin");
        }
        return messageResult;
    }

    @PostMapping("/logout")
    public MessageResult logout(HttpServletRequest request) {
        MessageResult messageResult = MessageResult.success();
        if (StpUtil.isLogin()) {
            StpUtil.logout();
            messageResult.setData("logoutSuccess");
        } else {
            messageResult.setData("logoutSuccess");
        }
        return messageResult;
    }


    @PostMapping("/v2/login")
    public MessageResult login(HttpServletRequest request) {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        Member member = new Member();
        member.setEmail(email);
        member.setPassword(password);

        JSONObject ret = new JSONObject();
        Member loginUser = memberService.login(member);
        if (loginUser == null) {
            return MessageResult.error(3000, "bad username or password");
        }

        StpUtil.login(loginUser.getId());
        ret.put(StpUtil.getTokenName(), StpUtil.getTokenValue());
        ret.put("uid", loginUser.getId());

        MemberLoginLog log = new MemberLoginLog();
        log.setCreateDate(new Date());
        log.setUid(loginUser.getId());
        log.setAccount(email);
        try {
            String ip = request.getHeader("X-Real-IP");
            if (StringUtils.isNotBlank(ip)) {
                log.setIp(ip);
                loginUser.setIp(ip);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        memberLoginLogService.insert(log);

        loginUser.setLastLoginTime(LocalDateTime.now());
        this.memberService.updateById(loginUser);


        MessageResult messageResult = MessageResult.success();
        messageResult.setData(ret);
        return messageResult;
    }

    @Resource
    private RedisTemplate redisTemplate;

    // ================= registration mail (externalized SMTP) =================
    // Defaults target the local postfix relay on 127.0.0.1:25 (this server already
    // relays to a working SMTP account); override via ex76483.mail.* in application.yml.
    @Value("${ex76483.mail.enabled:true}")
    private boolean mailEnabled;
    @Value("${ex76483.mail.host:127.0.0.1}")
    private String mailHost;
    @Value("${ex76483.mail.port:25}")
    private int mailPort;
    @Value("${ex76483.mail.ssl:false}")
    private boolean mailSsl;
    @Value("${ex76483.mail.auth:false}")
    private boolean mailAuth;
    @Value("${ex76483.mail.username:}")
    private String mailUsername;
    @Value("${ex76483.mail.password:}")
    private String mailPassword;
    @Value("${ex76483.mail.from:noreply@vexus.us.com}")
    private String mailFrom;
    @Value("${ex76483.mail.from-name:Vexus}")
    private String mailFromName;

    /**
     * Send the registration verification code. Throws on failure so that the HTTP
     * endpoint can report an error instead of silently pretending success.
     * The code is only written to redis AFTER the mail server accepted the message.
     */
    public void sentEmailRegCodeV2(String email, String code) throws Exception {
        if (!mailEnabled) {
            throw new MessagingException("mail disabled by ex76483.mail.enabled=false");
        }
        Session session = buildMailSession();
        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(mailFrom, mailFromName, "UTF-8"));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(email));

        Map<String, Object> model = new HashMap<>(16);
        model.put("code", code);
        model.put("year", String.valueOf(java.time.Year.now().getValue()));
        Configuration cfg = new Configuration(Configuration.VERSION_2_3_26);
        cfg.setClassForTemplateLoading(this.getClass(), "/templates");
        cfg.setDefaultEncoding("UTF-8");
        Template template = cfg.getTemplate("bindCodeEmail.ftl");
        String html = FreeMarkerTemplateUtils.processTemplateIntoString(template, model);

        message.setSubject("Verification code - " + mailFromName);
        message.setContent(html, "text/html; charset=UTF-8");
        Transport.send(message);

        log.info("send email ok for {} from {}", email, mailFrom);
        ValueOperations valueOperations = redisTemplate.opsForValue();
        valueOperations.set(SysConstant.EMAIL_REG_CODE_PREFIX + email, code, 10, TimeUnit.MINUTES);
    }

    private Session buildMailSession() {
        Properties prop = new Properties();
        prop.put("mail.smtp.host", mailHost);
        prop.put("mail.smtp.port", String.valueOf(mailPort));
        prop.put("mail.smtp.connectiontimeout", "10000");
        prop.put("mail.smtp.timeout", "20000");
        prop.put("mail.smtp.writetimeout", "20000");
        Authenticator auth = null;
        if (mailAuth) {
            prop.put("mail.smtp.auth", "true");
            auth = new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(mailUsername, mailPassword);
                }
            };
        }
        if (mailSsl) {
            prop.put("mail.smtp.ssl.enable", "true");
            prop.put("mail.smtp.ssl.checkserveridentity", "false");
            prop.put("mail.smtp.socketFactory.port", String.valueOf(mailPort));
            prop.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
        }
        return Session.getInstance(prop, auth);
    }

    @Resource
    private LocaleMessageSourceService localeMessageSourceService;

    @RequestMapping("/reg/email/code")
    @ResponseBody
    @Transactional(rollbackFor = Exception.class)
    public MessageResult sendRegEmail(HttpServletRequest request) {
        String email = request.getParameter("email");
        log.info("===sendRegEmail start email={}===", email);
        if (StringUtils.isBlank(email) || !ValidateUtil.isEmail(email)) {
            return MessageResult.error(500, "Invalid email address");
        }
        email = email.trim();
        if (memberService.emailIsExist(email)) {
            return MessageResult.error(500, "Email already registered");
        }
        String code = String.valueOf(GeneratorUtil.getRandomNumber(100000, 999999));
        ValueOperations valueOperations = redisTemplate.opsForValue();
        try {
            if (valueOperations.get(SysConstant.EMAIL_REG_CODE_PREFIX + email) != null) {
                return MessageResult.error(500, "Verification code already sent, please retry in 10 minutes");
            }
        } catch (Exception e) {
            log.warn("redis check failed: {}", e.getMessage());
        }
        try {
            sentEmailRegCodeV2(email, code);
        } catch (Exception e) {
            log.error("sendRegEmail failed for " + email + ": " + e.getMessage(), e);
            return MessageResult.error(500, "Failed to send verification email, please try again later");
        }
        return MessageResult.success("Verification code sent, valid for 10 minutes");
    }
}
