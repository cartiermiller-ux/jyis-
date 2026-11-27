package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.e4.entity.CollectSymbol;
import com.e4.service.CollectSymbolService;
import com.e4.service.LocaleMessageSourceService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/favor")
public class CollectController {
    @Resource
    private CollectSymbolService collectSymbolService;

    @Resource
    private LocaleMessageSourceService msService;

    /**
     * 添加自选
     *
     *
     * @param symbol
     * @return
     */
    @RequestMapping("add")
    public MessageResult addFavor(@RequestParam("symbol") String symbol) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();

        if (StringUtils.isEmpty(symbol)) {
            return MessageResult.error(500, msService.getMessage("SYMBOL_CANNOT_BE_EMPTY"));
        }
        CollectSymbol favorSymbol = collectSymbolService.findByMemberIdAndSymbol(uid, symbol);
        if (favorSymbol != null) {
            return MessageResult.error(500, msService.getMessage("SYMBOL_ALREADY_FAVORED"));
        }
        CollectSymbol favor = collectSymbolService.add(uid, symbol);
        if (favor !=null&&favor.getId()>0 ) {
            MessageResult messageResult=MessageResult.success();
            messageResult.setData(favor);
            return messageResult;
        }
        return MessageResult.error(msService.getMessage("EXAPI_ERROR"));
    }

    @RequestMapping("findV2024")
    public MessageResult findFavorV2024() {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();

        List<CollectSymbol> list= collectSymbolService.findByMemberId(uid);
        MessageResult messageResult=MessageResult.success();
        messageResult.setData(list);
        return  messageResult;
    }

    /**
     * 查询当前用户自选
     *
     *
     * @return 404
     */
    @RequestMapping("find")
    public MessageResult findFavor() {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();
        List<CollectSymbol> list= collectSymbolService.findByMemberId(uid);
        MessageResult messageResult=MessageResult.success();
        messageResult.setData(list);
        return messageResult;
    }

    /**
     * 删除自选
     *
     *
     * @param symbol
     * @return
     */
    @RequestMapping("delete")
    public MessageResult deleteFavor(@RequestParam("symbol") String symbol) {
        if (StringUtils.isEmpty(symbol)) {
            return MessageResult.error(msService.getMessage("SYMBOL_CANNOT_BE_EMPTY"));
        }
        Long uid = StpUtil.getLoginIdAsLong();
        CollectSymbol favorSymbol = collectSymbolService.findByMemberIdAndSymbol(uid, symbol);
        if (favorSymbol == null) {
            return MessageResult.error(msService.getMessage("FAVOR_NOT_EXISTS"));
        }
        collectSymbolService.delete(uid, symbol);
        return MessageResult.success(msService.getMessage("EXAPI_SUCCESS"));
    }
}
