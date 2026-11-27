package com.e4.controller;


import com.e4.entity.Announcement;
import com.e4.service.AnnouncementService;
import com.e4.utils.MessageResult;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("announcement")
public class AnnouncementController extends BaseController {
    @Autowired
    private AnnouncementService announcementService;

    @Autowired
    private RedisTemplate redisTemplate;


    /*@ApiOperation("全部")
    @GetMapping
    public MessageResult all() {
        List<Announcement> announcementList = announcementService.findAll();
        return success(announcementList);
    }*/
    //  http://127.0.0.1:9999/uc/announcement/page?lang=zh

    @PostMapping("page")
    public MessageResult page(
            @RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            @RequestParam(value = "lang", defaultValue = "en") String lang,
            HttpServletRequest request
    ) {
        //条件   zh_HK    CN

        String catId = request.getParameter("catId");

        List<Announcement> list = announcementService.page(pageNo, pageSize, lang, catId);

        return success(list);
    }

    @GetMapping("{id}")
    public MessageResult detail(@PathVariable("id") Long id) {
        Announcement announcement = announcementService.getById(id);
        Assert.notNull(announcement, "validate id!");
        return success(announcement);
    }

    /**
     * 根据ID获取当前公告及上一条和下一条
     *
     * @param id
     * @return
     */
//    @RequestMapping(value = "more", method = RequestMethod.POST)
//    public MessageResult moreDetail(@RequestParam("id") Long id, @RequestParam("lang") String paramLang, @RequestHeader(value = "lang") String lang) {
//        ValueOperations redisOperations = redisTemplate.opsForValue();
//        JSONObject result = (JSONObject) redisOperations.get(SysConstant.NOTICE_DETAIL + id);
//        if (result != null) {
//            return success(result);
//        } else {
//            JSONObject resultObj = new JSONObject();
//            Announcement announcement = announcementService.getById(id);
//            if (announcement == null)
//                return MessageResult.error("Announcement does not exist");
////            Assert.notNull(announcement, "validate id!");
//            resultObj.put("info", announcement);
//            resultObj.put("back", announcementService.getBack(id, lang));
//            resultObj.put("next", announcementService.getNext(id, lang));
//            redisOperations.set(SysConstant.NOTICE_DETAIL + id, resultObj, SysConstant.NOTICE_DETAIL_EXPIRE_TIME, TimeUnit.SECONDS);
//            return success(resultObj);
//        }
//    }


}
