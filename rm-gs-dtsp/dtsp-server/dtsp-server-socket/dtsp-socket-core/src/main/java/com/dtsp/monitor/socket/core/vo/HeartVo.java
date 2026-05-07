package com.dtsp.monitor.socket.core.vo;

import cn.hutool.core.util.HexUtil;
import cn.hutool.core.util.ObjectUtil;
import com.dtsp.monitor.socket.core.annotation.FieldLength;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.lang.reflect.Field;

/**
 * @version v1.0
 * @Description: TODO   心跳
 * @Author: mlx99
 * @Date: 2022/8/17 18:03
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HeartVo {

    /***
     * 响应结果
     */
    @FieldLength(len = 2)
    private byte[] result = {0x00,0x00} ;

    /***
     * 参数更新标志
     */
    @FieldLength(len = 1)
    private byte[] paramUpdate = {0x00};

    /***
     * 菜单更新标志
     */
    @FieldLength(len = 1)
    private byte[] menuUpdate = {0x00};

    /***
     * 白名单更新标志
     */
    @FieldLength(len = 1)
    private byte[] withListUpdate = {0x00};

    /***
     * 服务器时间：YYMMDDHHMMSS
     */
    @FieldLength(len = 6)
    private byte[] serverTime = {0x00,0x00,0x00,0x00,0x00,0x00} ;

    /***
     * 补采记录标志
     */
    @FieldLength(len = 1)
    private byte[] bcFlag = {0x00} ;

    /***
     * 补采流水号
     */
    @FieldLength(len = 4)
    private byte[] bcNo = {0x00,0x00,0x00,0x00} ;

    /***
     * 固件更新
     * 0x01：固件需要更新
     * 0x02：闪付模块固件需要更新
     * 0x00：固件不需要更新
     */
    @FieldLength(len = 1)
    private byte[] appUpdate = {0x00};

    /***
     * 公钥更新标志
     */
    @FieldLength(len = 1)
    private byte[] publicKeyUpdate = {0x00};

    /***
     * 秘钥更新标志
     */
    @FieldLength(len = 1)
    private byte[] keyUpdate = {0x00};

    /***
     * 米大师解码秘钥更新标志
     */
    @FieldLength(len = 1)
    private byte[] mdsKeyUpdate = {0x00};

    /***
     * 米大师离线风控更新标志
     */
    @FieldLength(len = 1)
    private byte[] mdsOfflineFlag = {0x00};

    /***
     * 航天五院码秘钥更新标志/新指令秘钥更新标志
     */
    @FieldLength(len = 1)
    private byte[] htKeyUpdate = {0x00};

    /***
     * 航天五院黑名单更新标志/实体卡代扣黑名单/四川工商学院黑名单标志
     */
    @FieldLength(len = 1)
    private byte[] htBlackFlag = {0x00};

    /***
     *  航天五院增量黑名单更新标志
     */
    @FieldLength(len = 1)
    private byte[] htAddBlackFlag = {0x00};

    /***
     *  航天五院增量删除黑名单标志
     */
    @FieldLength(len = 1)
    private byte[] htDelBlackFlag = {0x00};

    /***
     *  汇付通秘钥下传标识
     */
    @FieldLength(len = 1)
    private byte[] hytKeyFlag = {0x00};

    /***
     *  四川工商学院签证有效期(支付宝乘车码更新标识、支付宝乘车码配置参数)
     */
    @FieldLength(len = 7)
    private byte[] memo1 = {0x00,0x00,0x00,0x00,0x00,0x00,0x00};

    /***
     *  捷普公交参数下传标识
     */
    @FieldLength(len = 1)
    private byte[] memo2 = {0x00};

    /***
     *  日照互联互通白名单下传标识
     */
    @FieldLength(len = 1)
    private byte[] memo3 = {0x00};

    /***
     *  日照互联互通黑名单下传标识
     */
    @FieldLength(len = 1)
    private byte[] memo4 = {0x00};


    public String getString() {
        StringBuilder builder = new StringBuilder();
        // 获得类对象
        Class paramCls = this.getClass();
        Field[] fs = paramCls.getDeclaredFields();
        for(int i = 0; i < fs.length; i++)
        {
            Field f = fs[i];
            // 设置些属性是能够访问的
            f.setAccessible(true);
            // 获得此属性的值
            try {
                byte [] val = (byte[]) f.get(this);
                if(ObjectUtil.isNotEmpty(val)){
                    String tt = HexUtil.encodeHexStr(val).toUpperCase();
                    builder.append(tt);
                }
            }catch (IllegalAccessException e){
                continue;
            }
        }
        return builder.toString();
    }
}
