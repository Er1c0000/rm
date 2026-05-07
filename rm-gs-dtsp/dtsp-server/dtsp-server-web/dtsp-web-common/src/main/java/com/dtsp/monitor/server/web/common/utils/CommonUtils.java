package com.dtsp.monitor.server.web.common.utils;

import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class CommonUtils {
    /**
     * 去除重复是拒绝码
     *
     * @param str1
     * @param str2
     * @return
     */
    public static String removeDuplicates(String str1, String str2) {
        Set<String> codes = new HashSet<>();
        if (StringUtils.isNotEmpty(str1)) {
            codes.addAll(Arrays.stream(str1.split(",")).collect(Collectors.toSet()));
        }
        if (StringUtils.isNotEmpty(str2)) {
            codes.addAll(Arrays.stream(str2.split(",")).collect(Collectors.toSet()));
        }
        return codes.stream().collect(Collectors.joining(","));
    }

    public static String getChannel(String acceptorOrgNo) {
        String channel = "";
        if (!StringUtils.isEmpty(acceptorOrgNo)) {
            String firstNo = acceptorOrgNo.substring(0, 2);
            String midNo = acceptorOrgNo.substring(2, 4);
            if ("20".equals(firstNo) || "99".equals(midNo)) {
                channel = "CENTER";
            } else {
                channel = "BRANCH";
            }
        }
        return channel;
    }
}
