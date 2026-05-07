package com.dtsp.monitor.data.system.pub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.domain.SmsVerificationCode;

import java.util.List;

/**
 * 短信验证码发送Mapper接口
 * 
 * @author sh
 * @date 2024-12-13
 */
public interface SmsVerificationCodeMapper extends BaseMapper<SmsVerificationCode>
{
    /**
     * 查询短信验证码发送
     * 
     * @param id 短信验证码发送主键
     * @return 短信验证码发送
     */
    public SmsVerificationCode selectSmsVerificationCodeById(Long id);

    /**
     * 查询短信验证码发送列表
     * 
     * @param smsVerificationCode 短信验证码发送
     * @return 短信验证码发送集合
     */
    public List<SmsVerificationCode> selectSmsVerificationCodeList(SmsVerificationCode smsVerificationCode);

    /**
     * 新增短信验证码发送
     * 
     * @param smsVerificationCode 短信验证码发送
     * @return 结果
     */
    public int insertSmsVerificationCode(SmsVerificationCode smsVerificationCode);

    /**
     * 修改短信验证码发送
     * 
     * @param smsVerificationCode 短信验证码发送
     * @return 结果
     */
    public int updateSmsVerificationCode(SmsVerificationCode smsVerificationCode);

    /**
     * 删除短信验证码发送
     * 
     * @param id 短信验证码发送主键
     * @return 结果
     */
    public int deleteSmsVerificationCodeById(Long id);

    /**
     * 批量删除短信验证码发送
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSmsVerificationCodeByIds(String[] ids);
}
