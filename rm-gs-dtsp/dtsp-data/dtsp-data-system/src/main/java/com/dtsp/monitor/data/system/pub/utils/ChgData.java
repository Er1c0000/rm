package com.dtsp.monitor.data.system.pub.utils;

public class ChgData {
    private String field;
    private String value;
    private Integer datatype;

    public ChgData() {
    }

    public ChgData(String field, String value, Integer datatype) {
        this.field = field;
        this.value = value;
        this.datatype = datatype;
    }

    public String getField() {
        return field;
    }

    public void setField(String field) {
        this.field = field;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public Integer getDatatype() {
        return datatype;
    }

    public void setDatatype(Integer datatype) {
        this.datatype = datatype;
    }
}
