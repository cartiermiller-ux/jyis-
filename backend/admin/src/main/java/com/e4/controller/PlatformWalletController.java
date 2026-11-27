package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.Admin;
import com.e4.entity.PlatformWallet;
import com.e4.service.AdminService;
import com.e4.service.PlatformWalletService;
import com.e4.utils.MessageResult;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.google.zxing.BarcodeFormat;

import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import java.nio.file.Path;
import java.nio.file.FileSystems;

//平台钱包
@RestController
@RequestMapping("/platformWallet")
@Slf4j
public class PlatformWalletController {
    public static void generateQRCodeImage(String text, int width, int height, String filePath)
            throws Exception {
        try {
            //声明二维码写出者
            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            BitMatrix bitMatrix = qrCodeWriter.encode(text, BarcodeFormat.QR_CODE, width, height);
            Path path = FileSystems.getDefault().getPath(filePath);
            MatrixToImageWriter.writeToPath(bitMatrix, "PNG", path);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Resource
    private AdminService adminService;

    @PostMapping("save")
    @ResponseBody
    public MessageResult save(HttpServletRequest request){
        if (StpUtil.isLogin()) {
            Long adminId = StpUtil.getLoginIdAsLong();
            String tokenAddress = request.getParameter("tokenAddress");
            String id = request.getParameter("id");
            String remark = request.getParameter("remark");

            PlatformWallet po = null;
            if (StringUtils.isNotBlank(id)&&!"0".equals(id)) {
                po = this.platformWalletService.findOne(Long.valueOf(id));
            }else {
                po=new PlatformWallet();
            }

            log.info("管理员id==>" + adminId);
            Admin admin =this.adminService.getById(adminId);

            po.setCreateDate(new Date());
            po.setCreateBy(adminId);


            po.setTokenAddress(tokenAddress);
            if (StringUtils.isEmpty(remark)) {
                remark = "";
            }
            po.setRemark(remark);

            String name=request.getParameter("name");
            if (StringUtils.isNotBlank(name)) {
                po.setName(name);
            }

            String chainName=request.getParameter("chainName");
            if (StringUtils.isNotBlank(chainName)) {
                po.setChainName(chainName);
            }



            String minVal = request.getParameter("minVal");
            if (StringUtils.isBlank(minVal)) {
                po.setMinVal(BigDecimal.ZERO);
            } else {
                po.setMinVal(new BigDecimal(minVal));
            }
            Integer status = Integer.parseInt(request.getParameter("status"));
            po.setStatus(status);
            //
            String tokenAddress1=request.getParameter("tokenAddress1");
            if (StringUtils.isNotBlank(tokenAddress1)) {
                po.setTokenAddress1(tokenAddress1);
            }else {
                po.setTokenAddress1("");
            }

            String chainName1=request.getParameter("chainName1");
            if (StringUtils.isNotBlank(chainName1)) {
                po.setChainName1(chainName1);
            }else {
                po.setChainName1("");
            }

            String tokenAddress2=request.getParameter("tokenAddress2");
            if (StringUtils.isNotBlank(tokenAddress2)) {
                po.setTokenAddress2(tokenAddress2);
            }else {
                po.setTokenAddress2("");
            }
            String chainName2=request.getParameter("chainName2");
            if (StringUtils.isNotBlank(chainName2)) {
                po.setChainName2(chainName2);
            }else {
                po.setChainName2("");
            }

            String tokenAddress3=request.getParameter("tokenAddress3");
            if (StringUtils.isNotBlank(tokenAddress3)) {
                po.setTokenAddress3(tokenAddress3);
            }else {
                po.setTokenAddress3("");
            }
            String chainName3=request.getParameter("chainName3");
            if (StringUtils.isNotBlank(chainName3)) {
                po.setChainName3(chainName3);
            }else {
                po.setChainName3("");
            }

            String tokenAddress4=request.getParameter("tokenAddress4");
            if (StringUtils.isNotBlank(tokenAddress4)) {
                po.setTokenAddress4(tokenAddress4);
            }else {
                po.setTokenAddress4("");
            }
            String chainName4=request.getParameter("chainName4");
            if (StringUtils.isNotBlank(chainName4)) {
                po.setChainName4(chainName4);
            }else {
                po.setChainName4("");
            }


            if (po.getId()!=null&&po.getId()>0){
                this.platformWalletService.updateById(po);
            }else {
                this.platformWalletService.saveAndFlush(po);
            }

            return MessageResult.success();
        } else {
            return MessageResult.error(4000, "Not Login");
        }



    }




    @Resource
    private PlatformWalletService platformWalletService;

    @PostMapping("/page")
    public MessageResult memberPage(@RequestParam("pageNo") int pageNo,
                                    @RequestParam("pageSize") int pageSize, HttpServletRequest request
    ){

        List<PlatformWallet> list = platformWalletService.selectPage(pageNo,pageSize,null);



        int count = platformWalletService.selectCount();

        Page<PlatformWallet> page = new Page<>(pageSize, pageNo);
        page.setSize(pageSize);
        page.setCurrent(pageNo);
        page.setTotal(count);
        //计算分页总页数
        page.setPages(count %10 == 0 ? count/10 :count/10+1);
        page.setRecords(list);
        //return ResultVoUtil.success(page);

        //List<Member> memberList= adminMemberService.selectPage(pageNo,pageSize,email);
        MessageResult messageResult=MessageResult.success();
        messageResult.setData(page);
        return messageResult;
    }


}
