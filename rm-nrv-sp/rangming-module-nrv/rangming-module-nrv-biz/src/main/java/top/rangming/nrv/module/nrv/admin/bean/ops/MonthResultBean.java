package top.rangming.nrv.module.nrv.admin.bean.ops;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.io.Serializable;
@Data
public class MonthResultBean implements Serializable {
    private String address;
    private String code;
    public String name;
    public int data1;
    private int data2;
    private int data3;
    private int data4;
    private float data5;
    private float data6;
    private int data7;
    private int data8;
    private int data9;
    private int data10;
    private float data11;
    private int data12;
    private int data13;
    private int data14;
    private int data15;
    private int data16;
    private int data17;
    private int data18;
    private int data19;
    private int data20;
    private int data21;
    private int data22;
    private int data23;
    private int data24;

    public static MonthResultBean init(String address) {
        MonthResultBean bean = new MonthResultBean();
        bean.setAddress(address);
        bean.setData1(0);
        bean.setData2(0);
        bean.setData3(0);
        bean.setData4(0);
        bean.setData5(0.0F);
        bean.setData6(0.0F);
        bean.setData7(0);
        bean.setData8(0);
        bean.setData9(0);
        bean.setData10(0);
        bean.setData11(0.0F);
        bean.setData12(0);
        bean.setData13(0);
        bean.setData14(0);
        bean.setData15(0);
        bean.setData16(0);
        bean.setData17(0);
        bean.setData18(0);
        bean.setData19(0);
        bean.setData20(0);
        bean.setData21(0);
        bean.setData22(0);
        bean.setData23(0);
        bean.setData24(0);
        return bean;
    }

}