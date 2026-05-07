package com.dtsp.monitor.data.system.pub.utils;


import java.io.FileOutputStream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

import org.apache.commons.io.IOUtils;


public class FileUtils {
    private static final Logger LOGGER = LoggerFactory.getLogger(FileUtils.class);

    public static MultipartFile downloadAsStreamAndConvertToFile(String fileUrl) {
        try {
            String[] pathParts = fileUrl.split("/");
            String fileName = pathParts[pathParts.length - 1]; // 简单示例：从URL中提取文件名，请根据实际情况调整
            // 创建URL对象
            URL url = new URL(fileUrl);
            // 打开连接
            URLConnection connection = url.openConnection();
            InputStream inputStream = connection.getInputStream();
            MultipartFile file = new MockMultipartFile("file", fileName, "image/jpg", inputStream);
            return file;
        } catch (Exception e) {
            LOGGER.error("读取文件流，原因:", e);
        }
        return null;
    }


    public static File convertToFile(String fileUrl) {
        String[] pathParts = fileUrl.split("/");
        String fileName = pathParts[pathParts.length - 1]; // 简单示例：从URL中提取文件名，请根据实际情况调整
        String[] f = fileName.split(".");
        try {
            File tempFile = File.createTempFile(f[0], "."+f[1]);
            // 创建URL对象
            URL url = new URL(fileUrl);
            // 打开连接
            URLConnection connection = url.openConnection();
            InputStream inputStream = connection.getInputStream();
            tempFile.deleteOnExit();
            try (FileOutputStream out = new FileOutputStream(tempFile)) {
                IOUtils.copy(inputStream, out);
            }
            return tempFile;
        } catch (Exception e) {
            LOGGER.error("读取文件流，原因:", e);
        }
        return null;
    }


    public static void main(String[] args) {
        String fileUrl = "http://47.120.12.210:9000/dtsp/20240716/6wx8p74z8x0ff243jai8ayz682ql01gq_1721123082159.jpg";
        try {
            String[] pathParts = fileUrl.split("/");
            String fileName = pathParts[pathParts.length - 1]; // 简单示例：从URL中提取文件名，请根据实际情况调整
            // 创建URL对象
            URL url = new URL(fileUrl);
            // 打开连接
            URLConnection connection = url.openConnection();
            InputStream inputStream = connection.getInputStream();
            MultipartFile file = new MockMultipartFile("file", fileName, "image/jpg", inputStream);

            System.out.println(file.getBytes());
        } catch (Exception e) {
            LOGGER.error("读取文件流，原因:", e);
        }
    }
}
