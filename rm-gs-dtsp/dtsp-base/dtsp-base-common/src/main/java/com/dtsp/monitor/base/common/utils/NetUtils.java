package com.dtsp.monitor.base.common.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

public class NetUtils {
    private static final Logger LOG = LoggerFactory.getLogger(NetUtils.class);
    public static final String LOCAL_CYCLE_ADDRESS = "127.0.0.1";

    public NetUtils() {
    }

    public static List<String> getLocalHostIpAddr() {
        try {
            List<String> ipAddress = new ArrayList();
            Enumeration allNetInterfaces = NetworkInterface.getNetworkInterfaces();

            while(allNetInterfaces.hasMoreElements()) {
                NetworkInterface networkInterface = (NetworkInterface)allNetInterfaces.nextElement();
                Enumeration addresses = networkInterface.getInetAddresses();

                while(addresses.hasMoreElements()) {
                    InetAddress ip = (InetAddress)addresses.nextElement();
                    if (ip != null && ip instanceof Inet4Address && !ip.isLoopbackAddress() && !ip.getHostAddress().contains(":")) {
                        ipAddress.add(ip.getHostAddress());
                    }
                }
            }

            return ipAddress;
        } catch (SocketException var5) {
            LOG.error(var5.getMessage(), var5);
            return null;
        }
    }
}
