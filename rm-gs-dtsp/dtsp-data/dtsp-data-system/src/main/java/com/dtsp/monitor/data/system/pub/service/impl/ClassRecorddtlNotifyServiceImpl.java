package com.dtsp.monitor.data.system.pub.service.impl;


import cn.hutool.core.util.ObjectUtil;
import cn.hutool.crypto.Mode;
import cn.hutool.crypto.Padding;
import cn.hutool.crypto.symmetric.SM4;
import cn.hutool.crypto.symmetric.SymmetricCrypto;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.dtsp.monitor.base.common.constant.Sm4Constant;
import com.dtsp.monitor.base.common.utils.ResultUtil;
import com.dtsp.monitor.base.common.vo.Result;
import com.dtsp.monitor.data.system.pub.Vo.NotifyClassRecordDtlVo;
import com.dtsp.monitor.data.system.pub.domain.DtTeachRecorddtl;
import com.dtsp.monitor.data.system.pub.domain.SysConfig;
import com.dtsp.monitor.data.system.pub.mapper.SysConfigMapper;
import com.dtsp.monitor.data.system.pub.service.ClassRecorddtlNotifyService;
import com.dtsp.monitor.data.system.pub.service.IDtTeachRecorddtlService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Map;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/11/24 下午10:43
 * @Version 1.0
 */
@Lazy
@Slf4j
@Service
public class ClassRecorddtlNotifyServiceImpl implements ClassRecorddtlNotifyService {

    @Autowired
    private IDtTeachRecorddtlService recorddtlService;
    @Autowired
    private SysConfigMapper sysConfigMapper;


    @Override
    public Result reviewNotify(String reviewtype, Map<String, Object> map) {
        try{
            String key = "transfer_notify_url";
            SysConfig sysConfig = this.sysConfigMapper.checkConfigKeyUnique(key);
            if(ObjectUtil.isEmpty(sysConfig)){
                log.info("转入通知：未配置系统参数[{}]", key);
                return ResultUtil.error("未配置系统参数");
            }
            JSONObject json = new JSONObject();
            json.set("reviewtype", reviewtype);
            json.set("data", JSONUtil.parseObj(map));
            log.info("转入[{}]通知报文-request：{}", reviewtype, json);
            SymmetricCrypto sm4 = new SM4(Mode.ECB, Padding.PKCS5Padding, Sm4Constant.secret.getBytes(StandardCharsets.UTF_8));
            String encryptHex = sm4.encryptHex(json.toString());

            Result response = ResultUtil.data(encryptHex);
            log.info("转入[{}]通知报文-SM4：{}", reviewtype, JSONUtil.toJsonStr(response));
            String url = sysConfig.getConfigValue();

            String result = HttpUtil.createPost(url).timeout(10 * 1000)
                    .body(JSONUtil.toJsonStr(response))
                    .execute().body();
            log.info("转入通知报文-response：{}", result);
            return JSONUtil.toBean(result, Result.class);

            //return JSONUtil.toBean("{\"data\":null,\"errorcode\":0,\"message\":\"Success\"}", Result.class);
        }catch (Exception e){
            log.error("转入回调处理失败", e);
            //return ResultUtil.error("转入回调处理失败");
            throw new RuntimeException("处理失败：回调通知异常");
        }

    }

    @Override
    public void callClassNotify(NotifyClassRecordDtlVo request) {

    }

    @Async
    @Override
    public void callClassNotify(Long recorddtlId, String status, String errMsg) {
        DtTeachRecorddtl dtTeachRecorddtl = this.recorddtlService.getById(recorddtlId);
        String key = dtTeachRecorddtl.getPlatnum()+"_recorddtl_result_url";
        SysConfig sysConfig = this.sysConfigMapper.checkConfigKeyUnique(key);
        if(ObjectUtil.isEmpty(sysConfig)){
            log.info("学时审核通知：未配置系统参数[{}]", key);
            return;
        }
        try {
            NotifyClassRecordDtlVo request = NotifyClassRecordDtlVo.builder()
                    .carnum(dtTeachRecorddtl.getCarnum())
                    .inscode(dtTeachRecorddtl.getInscode())
                    .platnum(dtTeachRecorddtl.getPlatnum())
                    .recnum(dtTeachRecorddtl.getRecnum())
                    .stunum(dtTeachRecorddtl.getStunum())
                    .coachnum(dtTeachRecorddtl.getCoachnum())
                    .subjcode(dtTeachRecorddtl.getSubjcode())
                    .simunum(dtTeachRecorddtl.getDevnum())
                    .checktime(dtTeachRecorddtl.getDuration())
                    .chencksubject(dtTeachRecorddtl.getSubjectid().toString())
                    .checkresult(status)
                    .errmsg(errMsg)
                    .build();
            log.info("学时审核通知报文-request：{}", JSONUtil.toJsonStr(request));
            SymmetricCrypto sm4 = new SM4(Mode.ECB, Padding.PKCS5Padding, Sm4Constant.secret.getBytes(StandardCharsets.UTF_8));
            String encryptHex = sm4.encryptHex(JSONUtil.toJsonStr(request));
            Result response = ResultUtil.data(encryptHex);
            String url = sysConfig.getConfigValue();
            String result = HttpUtil.createPost(url).timeout(30*1000)
                    .body(JSONUtil.toJsonStr(response))
                    .execute().body();
            log.info("学时审核通知报文-response：{}", result);
        }catch (Exception e){
            log.error("学时审核通知，处理异常：{}", e);
        }

    }
}
