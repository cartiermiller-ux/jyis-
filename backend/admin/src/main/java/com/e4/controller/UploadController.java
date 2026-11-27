package com.e4.controller;

import com.e4.utils.MessageResult;
import com.e4.utils.UploadFileUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Slf4j
@Controller
@RequestMapping("/common/upload")
public class UploadController {

    private String savePath = "data/upload/{:cate}/{yyyy}{mm}{dd}/{time}{rand:6}";
    private String allowedFormat = ".jpg,.gif,.png";
    private long maxAllowedSize = 1024 * 10000;


    //上传本地图片
    @RequestMapping(value = "/local/image", method = RequestMethod.POST)
    @ResponseBody
    public String uploadLocalImage(HttpServletRequest request, HttpServletResponse response,
                                   @RequestParam("file") MultipartFile file) throws IOException {
        log.info(request.getSession().getServletContext().getResource("/").toString());
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        //验证文件类型
        String fileName = file.getOriginalFilename();
        String suffix = fileName.substring(fileName.lastIndexOf("."), fileName.length());
        if (!allowedFormat.contains(suffix.trim().toLowerCase())) {
            return MessageResult.error("不支持的图片类型").toString();
        }

        // 生成新的文件名
        String newFileName = generateNewFileName(fileName);
        newFileName=newFileName.replace("/","\\");

        String result = UploadFileUtil.uploadFile(file, newFileName);

        result = result.replace("\\", "/");



        if (result != null) {
            MessageResult mr = new MessageResult(0,"上传成功");
            mr.setData(result);
            return mr.toString();
        } else {
            MessageResult mr = new MessageResult(0, "上传失败");
            mr.setData(result);
            return mr.toString();
        }
    }

    private String generateNewFileName(String originalFileName) {
        String extension = "";
        int i = originalFileName.lastIndexOf('.');
        if (i > 0) {
            extension = originalFileName.substring(i + 1);
        }
        return System.currentTimeMillis() + "." + extension;
    }
}
