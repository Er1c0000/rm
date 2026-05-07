package com.dtsp.monitor.base.common.utils.business;

import cn.hutool.core.util.IdcardUtil;

import java.util.regex.Pattern;

public class BusinessUtil {

    /**
     * 隐藏身份证号
     * @param idno
     * @return
     */
    public static String hideIdno(String idno){

        String str =  "";
        if (idno.length() >= 18){
            String prx = "";
            for(int i  = 0 ; i <= idno.length() - 12 ; i++){
                prx += "*";
            }
            //身份证
            return idno.substring(0,8) + prx + idno.substring(idno.length() - 4 ,idno.length());
        }
        if (idno.length() > 6){
            int length = idno.length();
            for(int i = 0 ; i < length - 6 ; i++){
                str += "*";
            }
            str += idno.substring(length-6,length);
            return str;
        }
        return idno;
    }

    /**
     * 隐藏手机号
     * @param phone
     * @return
     */
    public static String hidePhone(String phone){
        String str =  "";
        if (phone.length() >= 7){
            String prx = "";
            for(int i  = 0 ; i <= phone.length() - 7 ; i++){
                prx += "*";
            }
            //身份证
            return phone.substring(0,3) + prx + phone.substring(phone.length() - 4 ,phone.length());
        }
        return str;
    }



    /**
     * 校验手机号合法性
     * @param mobile
     * @return
     */
    public static  Boolean checkMobile(String mobile){
        return  Pattern.matches("^(13[0-9]|14[01456879]|15[0-35-9]|16[2567]|17[0-8]|18[0-9]|19[0-35-9])\\d{8}$",mobile);
    }



}
