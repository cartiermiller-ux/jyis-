package com.e4.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.dao.AppConfigMapper;
import com.e4.dao.ContractCoinMapper;
import com.e4.dao.ContractOrderEntrustMapper;
import com.e4.dao.MemberContractWalletMapper;
import com.e4.entity.AppConfig;
import com.e4.entity.ContractOrderEntrust;
import com.e4.entity.MemberContractWallet;
import com.e4.utils.ContractOrderDirection;
import com.e4.utils.ContractOrderEntrustStatus;
import com.e4.utils.HttpClientUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Service
public class ContractOrderEntrustService {

    public IPage<ContractOrderEntrust> selectOrderPageV2(Long memberId, Long contractCoinId, int pageNo,
                                                         int pageSize, Integer traderOrderType, Integer status,
                                                         Integer direction,
                                                         Integer type,
                                                         String account
    ) {
        IPage<ContractOrderEntrust> page = new Page<>(pageNo, pageSize);
        IPage iPage = contractOrderEntrustMapper.selectOrderPageV2(page, memberId, contractCoinId, direction, type, status, traderOrderType,account);
        return iPage;
    }


    @Resource
    private AppConfigMapper appConfigMapper;
    @Resource
    private MemberContractWalletService memberContractWalletService;

    @Resource
    private MemberContractWalletMapper memberContractWalletMapper;

    public MemberContractWallet findUSDTWalletByMemberId(Long memberId) {
        QueryWrapper<MemberContractWallet> wrapper = new QueryWrapper<>();

        wrapper.eq("member_id", memberId);

        return this.memberContractWalletMapper.selectOne(wrapper);
    }

    /**
     * 撤销平仓委托
     *
     * @param order
     */
    public void cancelEntrust(ContractOrderEntrust order) {
        log.info("撤销委托==>2025-01-27");
        AppConfig appConfig = appConfigMapper.selectById(14L);
        String val = appConfig.getValue();

        BigDecimal closeFee = new BigDecimal(0);
        if (StringUtils.isNoneBlank(val)) {
            closeFee = new BigDecimal(appConfig.getValue());
        }
        closeFee = closeFee.multiply(order.getPrincipalAmount());//平仓手续费


        MemberContractWallet memberContractWallet = this.findUSDTWalletByMemberId(order.getMemberId());
        // 计算滑点成交价（市价下单时用此价格）
        String currency_name = order.getCoinSymbol();
        String url = "http://127.0.0.1:6004/market/binance/redis/getLatestQuotation?coin=" + currency_name.toLowerCase();
        String result = HttpClientUtil.get(url, null, null);
        log.info("币种返回=>" + result.toString());
        JSONObject jsonObject = JSONObject.parseObject(result);
        JSONObject resultCoin = jsonObject.getJSONObject("data");
        BigDecimal currentPrice = null;//下单时价格
        if (resultCoin != null) {
            currentPrice = resultCoin.getBigDecimal("close");
        }

        if (order.getDirection() == ContractOrderDirection.BUY) { // 买入平空


            BigDecimal principalAmount = order.getPrincipalAmount();
            // 计算平仓手续费


            // 扣除用户空仓持仓冻结和相应的保证金
            //memberContractWalletService.increaseUsdtBalance(memberContractWallet.getId(), principalAmount);
            // 增加用户余额 退还合约金额-手续费到用户U本位 USDT账户
            memberContractWalletService.increaseUsdtBalance(memberContractWallet.getId(), principalAmount);


            // 委托单设置状态
            order.setStatus(ContractOrderEntrustStatus.ENTRUST_CANCEL);
            order.setCloseStatus(1);//设置订单已经平仓
            order.setTradedVolume(order.getVolume());
            order.setTradedPrice(order.getOpenFee());
            order.setProfitAndLoss(new BigDecimal(0));

            this.updateById(order);


        } else { // 卖出平多


            BigDecimal principalAmount = order.getPrincipalAmount();


            memberContractWalletService.increaseUsdtBalance(memberContractWallet.getId(), principalAmount);


            // 委托单设置状态
            order.setCloseStatus(1);//已平仓
            order.setStatus(ContractOrderEntrustStatus.ENTRUST_CANCEL);
            order.setTradedVolume(order.getVolume());
            order.setTradedPrice(order.getOpenFee());
            order.setProfitAndLoss(new BigDecimal(0));

            this.updateById(order);


        }

    }


    public ContractOrderEntrust updateById(ContractOrderEntrust order) {
        contractOrderEntrustMapper.updateById(order);
        Long id = order.getId();
        if (id != null && id > 0) {
            order.setId(id);
        }
        return order;
    }

    public long queryEntrustingOrdersCountByContractCoinIdAndPattern(Long memberId, Long contractCoinId, Integer patterns) {
        return this.contractOrderEntrustMapper.queryEntrustingOrdersCountByContractCoinIdAndPattern(memberId, contractCoinId, patterns);
    }

    @Resource
    private ContractCoinMapper contractCoinMapper;

    @Resource
    private ContractOrderEntrustMapper contractOrderEntrustMapper;

    public IPage<ContractOrderEntrust> getClosedList(Long memberId, Long contractCoinId, int pageNo, int pageSize, Integer traderOrderType) {
        IPage<ContractOrderEntrust> page = new Page<>(pageNo, pageSize);
        IPage iPage = contractOrderEntrustMapper.selectPage(page, memberId, contractCoinId, -1, -1, ContractOrderEntrustStatus.ENTRUST_CLOSE, traderOrderType);
        return iPage;
    }

    //委托列表
    public IPage<ContractOrderEntrust> getCurrentEntrustList(Long memberId, Long contractCoinId, int pageNo, int pageSize, Integer traderOrderType) {
        IPage<ContractOrderEntrust> page = new Page<>(pageNo, pageSize);
        log.info("委托列表.....查询getCurrentEntrustList.");
        //IPage iPage= contractOrderEntrustMapper.selectPage(page,memberId,contractCoinId,-1,-1, 0);
        IPage iPage = contractOrderEntrustMapper.selectPage(page, memberId, contractCoinId, -1, -1, ContractOrderEntrustStatus.ENTRUST_ING, traderOrderType);
        return iPage;
    }


    //持仓列表
    public IPage<ContractOrderEntrust> getPositionList(Long memberId, Long contractCoinId, int pageNo, int pageSize, Integer traderOrderType, Integer status) {
        IPage<ContractOrderEntrust> page = new Page<>(pageNo, pageSize);
        IPage iPage = contractOrderEntrustMapper.selectPage(page, memberId, contractCoinId, -1, -1, status, traderOrderType);
        return iPage;
    }


    public ContractOrderEntrust save(ContractOrderEntrust order) {
        contractOrderEntrustMapper.insert(order);
        Long id = order.getId();
        if (id != null && id > 0) {
            order.setId(id);
        }
        return order;
    }

    /**
     * 查询所有需要处理的委托
     *
     * @return
     */
    public List<ContractOrderEntrust> findAllNeedMatch() {
        //return contractOrderEntrustRepository.findAllNeedMatch();
        return null;
    }


    /**
     * 查询指定币种某一个用户正在委托的订单(包含开仓订单和平仓订单）
     *
     * @param memberId
     * @param contractCoinId
     * @return
     */
    public long queryEntrustingOrdersCountByContractCoinId(Long memberId, Long contractCoinId) {

        return this.contractOrderEntrustMapper.queryEntrustingOrdersCountByContractCoinId(memberId, contractCoinId);
    }

    /**
     * 查找指定仓位模式开仓中的委托订单（仅查询开仓中的订单）- 指定币种
     *
     * @param memberId
     * @return
     */
    public List<ContractOrderEntrust> queryEntrustOpeningOrdersBySymbol(Long memberId, Long contractCoinId) {
        return contractOrderEntrustMapper.queryEntrustOpeningOrdersBySymbol(memberId, contractCoinId);
    }

    /**
     * 查找指定仓位模式平仓中的委托订单（仅查询平仓中的订单）- 指定币种
     *
     * @param memberId
     * @return
     */
    public List<ContractOrderEntrust> queryEntrustClosingOrdersBySymbolAndDirection(Long memberId, String symbol, Integer direction) {
        return this.contractOrderEntrustMapper.queryEntrustClosingOrdersBySymbolAndDirection(memberId, symbol, direction);
    }

    /**
     * 查询所有开仓中的订单
     *
     * @param memberId
     * @return
     */
    public List<ContractOrderEntrust> queryAllEntrustOpeningOrders(Long memberId) {
        return this.contractOrderEntrustMapper.queryAllEntrustOpeningOrders(memberId);
    }
    /**
     * 根据合约ID查询所有平中的订单
     * @param memberId
     * @return
     */
//    public List<ContractOrderEntrust> queryAllEntrustClosingOrdersByContractCoin(Long memberId, Long contractId, ContractOrderDirection direction) {
//        Criteria<ContractOrderEntrust> specification = new Criteria<ContractOrderEntrust>();
//        specification.add(Restrictions.eq("memberId", memberId, false));
//        specification.add(Restrictions.eq("contractId", contractId, false));
//        specification.add(Restrictions.eq("direction", direction, false));
//        specification.add(Restrictions.eq("entrustType", ContractOrderEntrustType.CLOSE, false));
//        specification.add(Restrictions.eq("status", ContractOrderEntrustStatus.ENTRUST_ING, false));
//        return contractOrderEntrustRepository.findAll(specification);
//    }
    /**
     * 查询指定用户指定币种当前所有开仓委托
     * @param memberId
     * @param symbol
     * @return
     */
//    public List<ContractOrderEntrust> queryAllEntrustOpeningOrdersBySymbol(Long memberId, String symbol) {
//        Criteria<ContractOrderEntrust> specification = new Criteria<ContractOrderEntrust>();
//
//        specification.add(Restrictions.eq("memberId", memberId, false));
//        specification.add(Restrictions.eq("symbol", symbol, false));
//        specification.add(Restrictions.eq("entrustType", ContractOrderEntrustType.OPEN, false));
//        specification.add(Restrictions.eq("status", ContractOrderEntrustStatus.ENTRUST_ING, false));
//        return contractOrderEntrustRepository.findAll(specification);
//    }

    /**
     * 查询指定用户指定币种当前所有开仓委托(分页)
     * @param memberId
     * @param contractCoinId
     * @return
     */
//    public Page<ContractOrderEntrust> queryPageEntrustingOrdersBySymbol(Long memberId, Long contractCoinId, int pageNo, int pageSize) {
//
//        Sort orders = new Sort(new Sort.Order(Sort.Direction.DESC, "createTime"));
//        Criteria<ContractOrderEntrust> specification = new Criteria<>();
//
//        PageRequest pageRequest = new PageRequest(pageNo - 1, pageSize, orders);
//
//        specification.add(Restrictions.eq("memberId", memberId, false));
//        specification.add(Restrictions.eq("contractId", contractCoinId, false));
//        specification.add(Restrictions.eq("status", ContractOrderEntrustStatus.ENTRUST_SUCCESS, false));
//
//        return contractOrderEntrustRepository.findAll(specification, pageRequest);
//    }

    /**
     * 查询指定用户指定币种所有历史委托(分页)
     * memberId
     *
     * @return
     */
    public IPage<ContractOrderEntrust> queryPageEntrustHistoryOrdersBySymbol(Long memberId, Long contractCoinId, int pageNo, int pageSize) {

//        Sort orders = new Sort(new Sort.Order(Sort.Direction.DESC, "createTime"));
//        Criteria<ContractOrderEntrust> specification = new Criteria<ContractOrderEntrust>();
//
//        PageRequest pageRequest = new PageRequest(pageNo - 1, pageSize, orders);
//
//        specification.add(Restrictions.eq("memberId", memberId, false));
//        specification.add(Restrictions.eq("contractId", contractCoinId, false));
//        specification.add(Restrictions.ne("status", ContractOrderEntrustStatus.ENTRUST_ING, false));
        IPage<ContractOrderEntrust> page = new Page<>(pageNo, pageSize);
        IPage iPage = contractOrderEntrustMapper.selectPage(page, memberId, contractCoinId, -1, -1, ContractOrderEntrustStatus.ENTRUST_CANCEL, -1);
        return iPage;
    }

    public ContractOrderEntrust findOne(Long entrustId) {
        return this.contractOrderEntrustMapper.selectById(entrustId);
    }

    public void updateStatus(Long id, ContractOrderEntrustStatus status) {
        UpdateWrapper<ContractOrderEntrust> updateMemberWrapper = Wrappers.update();
        updateMemberWrapper.set("status", status);
        updateMemberWrapper.eq("id", id);

        this.contractOrderEntrustMapper.update(updateMemberWrapper);
    }

//    public List<ContractOrderEntrust> loadUnMatchOrders(Long id) {
//        return contractOrderEntrustRepository.loadUnMatchOrders(id);
//    }

//    public List<ContractOrderEntrust> findAllByMemberIdAndContractId(long memberId, Long contractCoinId) {
//        return contractOrderEntrustRepository.findAllByMemberIdAndContractId(memberId, contractCoinId);
//    }

    /**
     * 查询可以返佣的订单
     * @return
     */
//    public List<ContractOrderEntrust> findCanRewardOrders() {
//        Criteria<ContractOrderEntrust> specification = new Criteria<ContractOrderEntrust>();
//        specification.add(Restrictions.eq("isReward", 0, false));
//        specification.add(Restrictions.eq("status", ContractOrderEntrustStatus.ENTRUST_SUCCESS, false));
//        return contractOrderEntrustRepository.findAll(specification);
//    }
}
