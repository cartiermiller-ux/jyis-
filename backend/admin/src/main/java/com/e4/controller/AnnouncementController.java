package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.Admin;
import com.e4.entity.Announcement;
import com.e4.entity.C2cOrder;
import com.e4.service.AdminService;
import com.e4.service.AnnouncementService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

/**
 *
 * @description 公告
 * @date
 */
@RestController
@RequestMapping("system/announcement")
@Slf4j
public class AnnouncementController extends BaseController {
    @Resource
    private AdminService adminService;

    @PostMapping("/v2/del")
    public MessageResult del(
            @RequestParam("id")Long id
    ) {
        this.announcementService.removeById(id);

        return success("操作成功");
    }

    @PostMapping("/v2/save")
    public MessageResult save(
            @RequestBody Announcement announcement,
            HttpServletRequest request
    ) {
        Long id=announcement.getId();
        announcement.setIsShow(true);
        announcement.setCreateTime(LocalDateTime.now());

        if (!StpUtil.isLogin()) {
            MessageResult messageResult=new MessageResult();
            messageResult.setCode(4000);//登录超时
            messageResult.setMessage("登录超时");
            return messageResult;
        }
        Long uid=StpUtil.getLoginIdAsLong();
        log.info("公告内容@@@@@@@@@@@@==>" + announcement.getContent());
        if (announcement.getId()!=null&&announcement.getId()>0){
            announcement.setUpdateBy(uid);
            announcement.setUpdateDate(new Date());
        }else {
            announcement.setCreateBy(uid);
            log.info("2025.保存平台公告==>" + announcement.getTitle());
            announcement.setCreateDate(new Date());
        }
        if (announcement.getId()!=null&&announcement.getId()>0){
            announcementService.updateById(announcement);
        }else {
            announcementService.save(announcement);
        }
        return success("操作成功");
    }

    @Resource
    private AnnouncementService announcementService;

    @PostMapping("page-query")
    public MessageResult page(@RequestParam("pageNo") int pageNo,
                                       @RequestParam("pageSize") int pageSize,
                                       HttpServletRequest request) {
        String lang = request.getParameter("lang");
        if (StringUtils.isBlank(lang)) {
            lang=null;
        }
        String announcementClassification = request.getParameter("announcementClassification");
        if (StringUtils.isBlank(announcementClassification)) {
            announcementClassification=null;
        }
        String isShow=request.getParameter("isShow");
        if (StringUtils.isBlank(isShow)) {
            isShow=null;
        }
        String keyword=request.getParameter("keyword");
        if (StringUtils.isBlank(keyword)) {
            keyword=null;
        }

        List<Announcement> list = announcementService.selectPage(pageNo,pageSize,lang,announcementClassification,isShow,keyword);





        int count = this.announcementService.selectCount(lang, announcementClassification,isShow,keyword);

        Page<Announcement> page = new Page<>(pageSize, pageNo);
        page.setSize(pageSize);
        page.setCurrent(pageNo);
        page.setTotal(count);
        //计算分页总页数
        page.setPages(count % 10 == 0 ? count / 10 : count / 10 + 1);
        page.setRecords(list);

        MessageResult messageResult = MessageResult.success();
        messageResult.setData(page);
        return messageResult;
    }
}
