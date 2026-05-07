package com.dtsp.monitor.server.web.response;

import com.dtsp.monitor.base.common.annotation.Excel;

public class TransferCoachResponse {

    /**
     * 教练员转入编号
     */
    @Excel(name = "教练员转入编号")
    private String transfernum;

    public String getTransfernum() {
        return transfernum;
    }

    public void setTransfernum(String transfernum) {
        this.transfernum = transfernum;
    }
}
