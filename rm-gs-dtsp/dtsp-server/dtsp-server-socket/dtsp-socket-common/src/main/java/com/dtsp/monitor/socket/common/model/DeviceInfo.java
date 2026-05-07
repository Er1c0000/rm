package com.dtsp.monitor.socket.common.model;

import com.dtsp.monitor.socket.common.framework.commons.transform.Bcd;
import com.dtsp.monitor.socket.common.protocol.commons.Charsets;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.io.*;
import java.time.LocalDate;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/7/23 下午4:40
 * @Version 1.0
 */

public class DeviceInfo {
    private LocalDate issuedAt;
    private int validAt;
    private String plateColor;
    private String plateNo;
    private String deviceId;

    public DeviceInfo() {
    }

    public LocalDate getIssuedAt() {
        return this.issuedAt;
    }

    public void setIssuedAt(LocalDate issuedAt) {
        this.issuedAt = issuedAt;
    }

    public int getValidAt() {
        return this.validAt;
    }

    public void setValidAt(int validAt) {
        this.validAt = validAt;
    }

    public String getPlateColor() {
        return this.plateColor;
    }

    public void setPlateColor(String plateColor) {
        this.plateColor = plateColor;
    }

    public String getPlateNo() {
        return this.plateNo;
    }

    public void setPlateNo(String plateNo) {
        this.plateNo = plateNo;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public static DeviceInfo formBytes(byte[] bytes) {
        try {
            ByteArrayInputStream bis = new ByteArrayInputStream(bytes);
            Throwable var2 = null;

            DeviceInfo var8;
            try {
                DataInputStream dis = new DataInputStream(bis);
                Throwable var4 = null;

                try {
                    DeviceInfo result = new DeviceInfo();
                    byte[] temp;
                    dis.read(temp = new byte[3]);
                    result.setIssuedAt(Bcd.toDate(temp));
                    result.setValidAt(dis.readUnsignedByte());
                    int len = dis.readUnsignedByte();
                    dis.read(temp = new byte[len]);
                    result.setDeviceId(new String(temp, Charsets.GBK));
                    var8 = result;
                } catch (Throwable var33) {
                    var4 = var33;
                    throw var33;
                } finally {
                    if (dis != null) {
                        if (var4 != null) {
                            try {
                                dis.close();
                            } catch (Throwable var32) {
                                var4.addSuppressed(var32);
                            }
                        } else {
                            dis.close();
                        }
                    }

                }
            } catch (Throwable var35) {
                var2 = var35;
                throw var35;
            } finally {
                if (bis != null) {
                    if (var2 != null) {
                        try {
                            bis.close();
                        } catch (Throwable var31) {
                            var2.addSuppressed(var31);
                        }
                    } else {
                        bis.close();
                    }
                }

            }

            return var8;
        } catch (IOException var37) {
            IOException e = var37;
            throw new RuntimeException(e);
        }
    }

    public static byte[] toBytes(DeviceInfo deviceToken) {
        try {
            ByteArrayOutputStream bos = new ByteArrayOutputStream(32);
            Throwable var2 = null;

            byte[] var6;
            try {
                DataOutputStream dos = new DataOutputStream(bos);
                Throwable var4 = null;

                try {
                    dos.write(Bcd.from(deviceToken.getIssuedAt()));
                    dos.writeByte(deviceToken.getValidAt());
                    byte[] bytes = deviceToken.getDeviceId().getBytes(Charsets.GBK);
                    dos.writeByte(bytes.length);
                    dos.write(bytes);
                    var6 = bos.toByteArray();
                } catch (Throwable var31) {
                    var4 = var31;
                    throw var31;
                } finally {
                    if (dos != null) {
                        if (var4 != null) {
                            try {
                                dos.close();
                            } catch (Throwable var30) {
                                var4.addSuppressed(var30);
                            }
                        } else {
                            dos.close();
                        }
                    }

                }
            } catch (Throwable var33) {
                var2 = var33;
                throw var33;
            } finally {
                if (bos != null) {
                    if (var2 != null) {
                        try {
                            bos.close();
                        } catch (Throwable var29) {
                            var2.addSuppressed(var29);
                        }
                    } else {
                        bos.close();
                    }
                }

            }

            return var6;
        } catch (IOException var35) {
            IOException e = var35;
            throw new RuntimeException(e);
        }
    }

    public String toString() {
        return (new ToStringBuilder(this)).append("issuedAt", this.issuedAt).append("validAt", this.validAt).append("plateColor", this.plateColor).append("plateNo", this.plateNo).append("deviceId", this.deviceId).toString();
    }
}
