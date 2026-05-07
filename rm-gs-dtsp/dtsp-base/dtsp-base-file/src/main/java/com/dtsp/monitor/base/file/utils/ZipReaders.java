package com.dtsp.monitor.base.file.utils;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.IORuntimeException;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.lang.Filter;
import cn.hutool.core.util.ZipUtil;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Enumeration;
import java.util.function.Consumer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

/**
 * @author xsj
 * @date 2022年04月29日 19:43
 **/
public class ZipReaders implements Closeable {
    private ZipFile zipFile;
    private ZipInputStream in;

    public static ZipReaders of(File zipFile, Charset charset) {
        return new ZipReaders(zipFile, charset);
    }

    public static ZipReaders of(InputStream in, Charset charset) {
        return new ZipReaders(in, charset);
    }

    public ZipReaders(File zipFile, Charset charset) {
        this.zipFile = ZipUtil.toZipFile(zipFile, charset);
    }

    public ZipReaders(ZipFile zipFile) {
        this.zipFile = zipFile;
    }

    public ZipReaders(InputStream in, Charset charset) {
        this.in = new ZipInputStream(in, charset);
    }

    public ZipReaders(ZipInputStream zin) {
        this.in = zin;
    }

    public InputStream get(String path) {
        if (null != this.zipFile) {
            ZipFile zipFile = this.zipFile;
            ZipEntry entry = zipFile.getEntry(path);
            if (null != entry) {
                return ZipUtil.getStream(zipFile, entry);
            }
        } else {
            try {
                this.in.reset();

                ZipEntry zipEntry;
                while(null != (zipEntry = this.in.getNextEntry())) {
                    if (zipEntry.getName().equals(path)) {
                        return this.in;
                    }
                }
            } catch (IOException var4) {
                throw new IORuntimeException(var4);
            }
        }

        return null;
    }

    public File readTo(File outFile) throws IORuntimeException {
        return this.readTo(outFile, (Filter)null);
    }

    public File readTo(File outFile, Filter<ZipEntry> entryFilter) throws IORuntimeException {
        this.read((zipEntry) -> {
            if (null == entryFilter || entryFilter.accept(zipEntry)) {
                String name = zipEntry.getName();
                String[] names = zipEntry.getName().split("/");
                if(names.length>1){
                    name = names[names.length-1];
                }else{
                    name = names[0];
                }
                File outItemFile = FileUtil.file(outFile, name);
                if (!zipEntry.isDirectory()) {
                    Object in;
                    if (null != this.zipFile) {
                        in = ZipUtil.getStream(this.zipFile, zipEntry);
                    } else {
                        in = this.in;
                    }
                    System.out.println("写文件："+outItemFile.getName());
                    FileUtil.writeFromStream((InputStream)in, outItemFile, false);
                }
                /*if (zipEntry.isDirectory()) {
                    outItemFile.mkdirs();
                } else {
                    Object in;
                    if (null != this.zipFile) {
                        in = ZipUtil.getStream(this.zipFile, zipEntry);
                    } else {
                        in = this.in;
                    }

                    FileUtil.writeFromStream((InputStream)in, outItemFile, false);
                }*/
            }

        });
        return outFile;
    }

    public ZipReaders read(Consumer<ZipEntry> consumer) throws IORuntimeException {
        if (null != this.zipFile) {
            this.readFromZipFile(consumer);
        } else {
            this.readFromStream(consumer);
        }

        return this;
    }

    public void close() throws IORuntimeException {
        if (null != this.zipFile) {
            IoUtil.close(this.zipFile);
        } else {
            IoUtil.close(this.in);
        }

    }

    private void readFromZipFile(Consumer<ZipEntry> consumer) {
        Enumeration em = this.zipFile.entries();

        while(em.hasMoreElements()) {
            consumer.accept((ZipEntry) em.nextElement());
        }

    }

    private void readFromStream(Consumer<ZipEntry> consumer) throws IORuntimeException {
        try {
            ZipEntry zipEntry;
            while(null != (zipEntry = this.in.getNextEntry())) {
                consumer.accept(zipEntry);
            }

        } catch (IOException var3) {
            throw new IORuntimeException(var3);
        }
    }
}
