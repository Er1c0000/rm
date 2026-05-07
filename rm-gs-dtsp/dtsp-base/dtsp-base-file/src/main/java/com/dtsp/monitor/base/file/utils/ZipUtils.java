package com.dtsp.monitor.base.file.utils;

import cn.hutool.core.exceptions.UtilException;
import cn.hutool.core.util.CharsetUtil;

import java.io.File;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.zip.ZipInputStream;

/**
 * @author xsj
 * @date 2022年04月29日 19:28
 **/
public class ZipUtils {
    public static File unzip(InputStream in, File outFile, Charset charset) throws UtilException {
        if (null == charset) {
            charset = CharsetUtil.defaultCharset();
        }
        return unzip(new ZipInputStream(in, charset), outFile);
    }

    public static File unzip(ZipInputStream zipStream, File outFile) throws UtilException {
        ZipReaders reader = new ZipReaders(zipStream);
        Throwable var3 = null;

        try {
            reader.readTo(outFile);
        } catch (Throwable var12) {
            var3 = var12;
            throw var12;
        } finally {
            if (reader != null) {
                if (var3 != null) {
                    try {
                        reader.close();
                    } catch (Throwable var11) {
                        var3.addSuppressed(var11);
                    }
                } else {
                    reader.close();
                }
            }

        }

        return outFile;
    }
}
