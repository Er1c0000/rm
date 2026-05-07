package top.rangming.dt.module.dt.controller.admin.databoard.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 返回给dt的vo
 * @author rena
 */
@Data
public class DataBoardVO {
    //报名数
    private Long enrollCnt;
    /** 支付笔数 */
    private Long payCnt;

    /** 支付金额 */
    private BigDecimal payAmt;

    /** 结算笔数 */
    private Long settleCnt;


    /** 结算金额 */
    private BigDecimal settleAmt;



    //冻结资金
    private BigDecimal jgamt;
}
