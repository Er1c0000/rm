package com.dtsp.monitor.server.web.request;

import lombok.Data;

@Data
public class StudentDelRequest {
    /**
     * 培训机构编号
     */
    private String inscode;
    /**
     * 证件类型
     */
    private String cardtype;
    /**
     * 证件号
     */
    private String idcard;

    public String getInscode() {
        return inscode;
    }

    public void setInscode(String inscode) {
        this.inscode = inscode;
    }

    public String getIdcard() {
        return idcard;
    }

    public void setIdcard(String idcard) {
        this.idcard = idcard;
    }

    public String getCardtype() {
        return cardtype;
    }

    public void setCardtype(String cardtype) {
        this.cardtype = cardtype;
    }
}
