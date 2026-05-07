package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/12/13 下午4:28
 * @Version 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("sms_verification_code")
public class SmsVerificationCode implements Serializable {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("phone_number")
    private String phoneNumber;

    @TableField(value = "verification_code")
    private String verificationCode;

    @TableField(value = "send_time")
    private LocalDateTime sendTime;

    @TableField(value = "expire_time")
    private LocalDateTime expireTime;

    @TableField(value = "status")
    private Integer status;

}
