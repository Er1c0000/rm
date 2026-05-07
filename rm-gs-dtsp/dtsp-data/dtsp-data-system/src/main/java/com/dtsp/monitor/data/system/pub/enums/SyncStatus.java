package com.dtsp.monitor.data.system.pub.enums;


/**
 * @Author tzy
 * @Date: 2024-6-23
 * @Description:备案状态
 */
public enum SyncStatus {
    SUMIT(0,"提交待备案"),
    WAIT(1,"申请备案中"),
    COMPLETE(2,"已备案"),
    UPDATE(3,"修改未备案"),
    ROLLBACK(4,"打回待重新备案");
    private Integer code;

    private String msg;

    SyncStatus(Integer code, String msg){
        this.code = code;
        this.msg = msg;
    }

    public Integer getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}
