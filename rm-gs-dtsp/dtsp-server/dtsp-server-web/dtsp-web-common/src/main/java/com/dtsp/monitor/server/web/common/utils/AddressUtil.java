package com.dtsp.monitor.server.web.common.utils;

import org.apache.commons.lang3.StringUtils;

import java.io.UnsupportedEncodingException;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AddressUtil {

    /**
     * 解析地址
     *
     * @param address
     * @return
     */
    public static Map<String, String> getAddressInfo(String address) {
        //1级 省 自治区  2级 市 自治州 地区 3级：区县市旗(镇？)
        String province = null, city = null, provinceAndCity = null, town = null, detail = null;
        Map<String, String> row = new LinkedHashMap<>();
        List<Map<String, String>> table = new ArrayList<>();
        Map<String, String> resultMap = new HashMap<>(4);

        if (address.startsWith("香港特别行政区")) {
            resultMap.put("province", "香港");
            return resultMap;
        } else if (address.contains("澳门特别行政区")) {
            resultMap.put("province", "澳门");
            return resultMap;
        } else if (address.contains("台湾")) {
            resultMap.put("province", "台湾");
            return resultMap;
        } else {
            //普通地址
            String regex = "((?<provinceAndCity>[^市]+市|.*?自治州|.*?延边州|.*?区|.*县)(?<town>[^区]+区|.*?市|.*?县|.*?路|.*?街|.*?道|.*?镇|.*?旗)(?<detailAddress>.*))";
            Matcher m = Pattern.compile(regex).matcher(address);
            while (m.find()) {
                provinceAndCity = m.group("provinceAndCity");
                String regex2 = "((?<province>[^省]+省|.+自治区|上海市|北京市|天津市|重庆市|上海|北京|天津|重庆)(?<city>.*))";
                Matcher m2 = Pattern.compile(regex2).matcher(provinceAndCity);
                while (m2.find()) {
                    province = m2.group("province");
                    row.put("province", province == null ? "" : province.trim());
                    city = m2.group("city");
                    row.put("city", city == null ? "" : city.trim());
                }
                town = m.group("town");
                row.put("town", town == null ? "" : town.trim());
                detail = m.group("detailAddress");
                table.add(row);
            }
        }
        if (table != null && table.size() > 0) {
            if (StringUtils.isNotBlank(table.get(0).get("province"))) {
                province = table.get(0).get("province");
                //对自治区进行处理
                if (province.contains("自治区")) {
                    if (province.contains("内蒙古")) {
                        province = province.substring(0, 3);
                    } else {
                        province = province.substring(0, 2);
                    }

                }
            }
            if (StringUtils.isNotBlank(province)) {
                if (StringUtils.isNotBlank(table.get(0).get("city"))) {
                    city = table.get(0).get("city");
                    if (city.equals("上海市") || city.equals("重庆市") || city.equals("北京市") || city.equals("天津市")) {
                        province = table.get(0).get("city");
                    }
                } else if (province.equals("上海市") || province.equals("重庆市") || province.equals("北京市") || province.equals("天津市")) {
                    city = province;
                }
            }

        } else {
            return resultMap;
        }
        resultMap.put("province", province);
        resultMap.put("city", city);
        resultMap.put("town", town);
        resultMap.put("detail", town + detail);
        return resultMap;
    }
    /**
     * 截取时考虑了第pLen、第pLen+1个字节为一个占两字节的字符的情况
     *
     * @param pContent
     * @param pLen
     * @return
     */
    public static Map<String, String> stingLenProcessOk(String pContent, int pLen) throws UnsupportedEncodingException {
        //由于JAVA的String的length是判断字符的个数，但后台数据库是根据指定编码（如GBK）保存数据的，所以JAVA的字符长度判断需根据字节判断,
        Map<String, String> str = new HashMap<>(2);
        if (pContent != null) {
            byte[] bytes = pContent.getBytes("GBK");
            if (bytes.length > pLen) {
                int tempLen = new String(bytes, 0, pLen, "GBK").length();
                //根据tempLen长度截取原字符串
                String firstContent = pContent.substring(0, tempLen);
                String secondContent = pContent.substring(tempLen);
                bytes = firstContent.getBytes("GBK");
                //如果第totalLen、第totalLen+1个字节正好是一个汉字，String的substring方法会返回一个完整的汉字，导致长度为totalLen+1（超过totalLen），所以再次对pContent的长度进行字节判断与处理
                if (bytes.length > pLen) {
                    firstContent = pContent.substring(0, tempLen - 1);
                    secondContent = pContent.substring(tempLen - 1);
                }
                str.put("firstContent", firstContent);
                str.put("secondContent", secondContent);
            }
        }
        return str;
    }

}