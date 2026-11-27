package com.e4.utils;

/**
 * 用户委托单状态
 */
public class ContractOrderEntrustStatus {

    // 用户委托状态
    //1:委托中/2:已撤销/3:委托失败/4:委托成功
    public static final Integer ENTRUST_ING=0;//正在委托中
    public static final Integer ENTRUST_CANCEL=1; //已撤销
    public static final Integer  ENTRUST_FAILURE=2;//委托失败
    public static final Integer ENTRUST_SUCCESS= 3;//委托成功-也就是当前持仓中
    public static final Integer ENTRUST_CLOSE= 4; //已平仓
}
