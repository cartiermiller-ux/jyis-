import io, re, sys

SRC = r"C:\Users\Admin\Desktop\新任务\deploy76483\src\全开源Java多语言综合交易所源码-76483\java\user\src\main\java\com\e4\controller\MemberController.java"
OUT = r"C:\Users\Admin\Desktop\新任务\deploy76483\build\patch\MemberController.java"

t = io.open(SRC, "r", encoding="utf-8").read()

# ---- 1) import Value ----
if "org.springframework.beans.factory.annotation.Value" not in t:
    t = t.replace(
        "import org.springframework.beans.factory.annotation.Autowired;",
        "import org.springframework.beans.factory.annotation.Autowired;\nimport org.springframework.beans.factory.annotation.Value;",
        1,
    )

# ---- 2) fields right after class declaration ----
fields = '''public class MemberController extends BaseController {

    // ==== SMTP configurable via /opt/ex76483/config/user/application.yml (ex76483.mail.*) ====
    @Value("${ex76483.mail.host:smtp.share-email.com}")
    private String mailHost;
    @Value("${ex76483.mail.port:465}")
    private int mailPort;
    @Value("${ex76483.mail.ssl:true}")
    private boolean mailSsl;
    @Value("${ex76483.mail.username:noreply@vexus.us.com}")
    private String mailUsername;
    @Value("${ex76483.mail.password:}")
    private String mailPassword;
    @Value("${ex76483.mail.from:noreply@vexus.us.com}")
    private String mailFrom;
    @Value("${ex76483.mail.from-name:Vexus}")
    private String mailFromName;
'''
t = t.replace("public class MemberController extends BaseController {", fields, 1)

# ---- 3) replace sentEmailRegCodeV2 method ----
m = re.search(r"    @Async\s*\n    public void sentEmailRegCodeV2\(String email, String code\) throws Exception \{.*?\n    \}\n", t, re.S)
if not m:
    sys.exit("sentEmailRegCodeV2 not found")
new_method = '''    public void sentEmailRegCodeV2(String email, String code) throws Exception {
        ValueOperations valueOperations = redisTemplate.opsForValue();

        Properties prop = new Properties();
        prop.put("mail.smtp.host", mailHost);
        prop.put("mail.smtp.port", String.valueOf(mailPort));
        prop.put("mail.smtp.auth", "true");
        prop.put("mail.smtp.connectiontimeout", "15000");
        prop.put("mail.smtp.timeout", "15000");
        prop.put("mail.smtp.writetimeout", "15000");
        if (mailSsl) {
            prop.put("mail.smtp.ssl.enable", "true");
            prop.put("mail.smtp.socketFactory.port", String.valueOf(mailPort));
            prop.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
            prop.put("mail.smtp.socketFactory.fallback", "false");
            prop.put("mail.smtp.ssl.trust", mailHost);
        } else {
            prop.put("mail.smtp.starttls.enable", "true");
        }

        Session session = Session.getInstance(prop,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(mailUsername, mailPassword);
                    }
                });

        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(mailFrom, mailFromName, "UTF-8"));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(email));

        Map<String, Object> model = new HashMap<>(16);
        model.put("code", code);
        Configuration cfg = new Configuration(Configuration.VERSION_2_3_26);
        cfg.setClassForTemplateLoading(this.getClass(), "/templates");
        Template template = cfg.getTemplate("bindCodeEmail.ftl");
        String html = FreeMarkerTemplateUtils.processTemplateIntoString(template, model);

        message.setSubject("Vexus Verification Code");
        message.setContent(html, "text/html;charset=UTF-8");
        Transport.send(message);

        log.info("send email for {}, content:{}", email, html);
        valueOperations.set(SysConstant.EMAIL_REG_CODE_PREFIX + email, code, 10, TimeUnit.MINUTES);
    }
'''
t = t[: m.start()] + new_method + t[m.end():]

# ---- 4) replace sendRegEmail endpoint ----
m2 = re.search(r"    @RequestMapping\(\"/reg/email/code\"\).*?\n    \}\n\}", t, re.S)
if not m2:
    sys.exit("sendRegEmail not found")
new_endpoint = '''    @RequestMapping("/reg/email/code")
    @ResponseBody
    public MessageResult sendRegEmail(HttpServletRequest request) {
        String email = request.getParameter("email");
        log.info("===sendRegEmail==== email={}", email);
        if (!ValidateUtil.isEmail(email)) {
            return error(localeMessageSourceService.getMessage("WRONG_EMAIL"));
        }
        if (memberService.emailIsExist(email)) {
            return error(localeMessageSourceService.getMessage("EMAIL_ALREADY_BOUND"));
        }
        String code = String.valueOf(GeneratorUtil.getRandomNumber(100000, 999999));
        ValueOperations valueOperations = redisTemplate.opsForValue();
        try {
            if (valueOperations.get(SysConstant.EMAIL_REG_CODE_PREFIX + email) != null) {
                return error(localeMessageSourceService.getMessage("EMAIL_ALREADY_SEND"));
            }
        } catch (Exception e) {
            log.warn("check email code cache failed: {}", e.getMessage());
        }
        try {
            sentEmailRegCodeV2(email, code);
            log.info("===sendRegEmail ok==== email={}", email);
        } catch (Exception e) {
            log.error("sendRegEmail failed: " + e.getMessage(), e);
            return error(localeMessageSourceService.getMessage("SEND_FAILED"));
        }
        return success(localeMessageSourceService.getMessage("SENT_SUCCESS_TEN"));
    }
}'''
t = t[: m2.start()] + new_endpoint + t[m2.end():]

import os
os.makedirs(os.path.dirname(OUT), exist_ok=True)
io.open(OUT, "w", encoding="utf-8", newline="\n").write(t)
print("patched ->", OUT, "len=", len(t))
