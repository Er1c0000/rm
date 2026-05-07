package com.dtsp.monitor.data.system.pub.service.impl;

import cn.hutool.cache.Cache;
import cn.hutool.cache.CacheUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.domain.entity.SysUser;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.data.system.pub.domain.SmsVerificationCode;
import com.dtsp.monitor.data.system.pub.domain.SysConfig;
import com.dtsp.monitor.data.system.pub.mapper.SmsVerificationCodeMapper;
import com.dtsp.monitor.data.system.pub.mapper.SysConfigMapper;
import com.dtsp.monitor.data.system.pub.mapper.SysUserMapper;
import com.dtsp.monitor.data.system.pub.service.ISmsVerificationCodeService;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 短信验证码发送Service业务层处理
 * 
 * @author sh
 * @date 2024-12-13
 */
@Slf4j
@Service
public class SmsVerificationCodeServiceImpl extends ServiceImpl<SmsVerificationCodeMapper, SmsVerificationCode> implements ISmsVerificationCodeService
{

    private static Cache<String, SmsVerificationCode> fifoCache = CacheUtil.newFIFOCache(300);

    @Autowired
    private SmsVerificationCodeMapper smsVerificationCodeMapper;

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private SysConfigMapper configMapper;

    /**
     * 查询短信验证码发送
     * 
     * @param id 短信验证码发送主键
     * @return 短信验证码发送
     */
    @Override
    public SmsVerificationCode selectSmsVerificationCodeById(Long id)
    {
        return smsVerificationCodeMapper.selectSmsVerificationCodeById(id);
    }

    /**
     * 查询短信验证码发送列表
     * 
     * @param smsVerificationCode 短信验证码发送
     * @return 短信验证码发送
     */
    @Override
    public List<SmsVerificationCode> selectSmsVerificationCodeList(SmsVerificationCode smsVerificationCode)
    {
        return smsVerificationCodeMapper.selectSmsVerificationCodeList(smsVerificationCode);
    }

    /**
     * 新增短信验证码发送
     * 
     * @param smsVerificationCode 短信验证码发送
     * @return 结果
     */
    @Override
    public int insertSmsVerificationCode(SmsVerificationCode smsVerificationCode)
    {
        return smsVerificationCodeMapper.insertSmsVerificationCode(smsVerificationCode);
    }

    /**
     * 修改短信验证码发送
     * 
     * @param smsVerificationCode 短信验证码发送
     * @return 结果
     */
    @Override
    public int updateSmsVerificationCode(SmsVerificationCode smsVerificationCode)
    {
        return smsVerificationCodeMapper.updateSmsVerificationCode(smsVerificationCode);
    }

    /**
     * 批量删除短信验证码发送
     * 
     * @param ids 需要删除的短信验证码发送主键
     * @return 结果
     */
    @Override
    public int deleteSmsVerificationCodeByIds(String ids)
    {
        return smsVerificationCodeMapper.deleteSmsVerificationCodeByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除短信验证码发送信息
     * 
     * @param id 短信验证码发送主键
     * @return 结果
     */
    @Override
    public int deleteSmsVerificationCodeById(Long id)
    {
        return smsVerificationCodeMapper.deleteSmsVerificationCodeById(id);
    }

    @Override
    public boolean verifySmsCode(String phone, String smsCode) {
        SmsVerificationCode isCode = fifoCache.get(phone, false);
        if(ObjectUtil.isEmpty(isCode)){
            log.info("[{}]短信验证码已过期", phone);
            return false;
        }

        SmsVerificationCode code = this.getById(isCode.getId());
        if(code.getStatus() == 1){
            log.info("[{}]短信验证码已使用", phone);
            return false;
        }

        if(smsCode.equals(isCode.getVerificationCode())){
            SmsVerificationCode update = new SmsVerificationCode();
            update.setId(isCode.getId());
            update.setStatus(1);
            boolean bo = this.updateById(update);
            fifoCache.remove(phone);
            return bo;
        }
        return false;
    }

    @Override
    public boolean sendSmsCode(String phone) {
        String smsCode = RandomUtil.randomNumbers(6);
        SmsVerificationCode isCode = fifoCache.get(phone, false);
        if(ObjectUtil.isNotEmpty(isCode)){
            log.error("短信发送间隔时间不超过300秒，发送频繁。");
            return false;
        }
        SysUser sysUser = this.sysUserMapper.selectUserByPhoneNumber(phone);
        if(ObjectUtil.isEmpty(sysUser)){
            log.error("不存在的用户，发送失败。");
            return false;
        }
        SysConfig apiUrlConfig = this.configMapper.checkConfigKeyUnique("sms_code_login_api_url");
        if(ObjectUtil.isEmpty(apiUrlConfig)){
            log.error("没配置短信接口地址，暂不支持该功能");
            return false;
        }
        SysConfig apiConfig = this.configMapper.checkConfigKeyUnique("sms_code_login_api_config");
        if(ObjectUtil.isEmpty(apiConfig)){
            log.error("没配置短信接口参数，暂不支持该功能");
            return false;
        }

        String apiUrl = apiUrlConfig.getConfigValue() + "/user/jp/getvercode";
        JSONObject json = JSONUtil.parseObj(apiConfig.getConfigValue());
        json.set("name", sysUser.getUserName());
        json.set("mobile", phone);

        //todo 发送短信验证码，成功后保存验证码到缓存
        log.info("发送短信：{}，{}", apiUrl, json.toString());
        String result = HttpUtil.post(apiUrl, json.toString(), 30 * 1000);
        log.info("发送短信结果：{}", result);
        SmsCodeResult res = JSONUtil.toBean(result, SmsCodeResult.class);
        if(res.getCode() == 0){
            String code =  res.getData().toString();
            // 保存验证码到数据库
            SmsVerificationCode smsVerificationCode = new SmsVerificationCode();
            smsVerificationCode.setPhoneNumber(phone);
            smsVerificationCode.setVerificationCode(code);
            smsVerificationCode.setSendTime(LocalDateTime.now());
            smsVerificationCode.setExpireTime(LocalDateTime.now().plusMinutes(2));
            smsVerificationCode.setStatus(0); // 未使用
            this.save(smsVerificationCode);
            fifoCache.put(phone, smsVerificationCode, 300 * 1000);
            return true;
        }else {
            log.error("发送短信验证码失败：{}[{}]", res.getMessage(), res.getCode());
        }
        return false;

    }

    @Data
    public static class SmsCodeResult {
        private Integer code;
        private String message;
        private String data;
        private boolean success;
    }
}

