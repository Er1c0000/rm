package com.dtsp.monitor.data.system.rule.handler;

import com.dtsp.monitor.api.face.remote.FaceControllerClient;
import com.dtsp.monitor.data.system.pub.domain.DtPlatConfigTimeChecks;
import com.dtsp.monitor.data.system.pub.domain.DtTeachRecorddtl;
import com.dtsp.monitor.data.system.pub.service.IDtFileService;
import com.dtsp.monitor.data.system.rule.PlatTimeCheckRule;
import com.dtsp.monitor.data.system.rule.result.PlatTimeCheckRuleResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Objects;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/10/27 下午4:06
 * @Version 1.0
 */
@Slf4j
@Service
public class Subject3InAreaRuleHandler implements PlatTimeCheckRule {

    @Autowired
    private IDtFileService fileService;

    @Resource
    private FaceControllerClient faceControllerClient;

    @Override
    public PlatTimeCheckRuleResult checkTimeRule(DtTeachRecorddtl dtl, DtPlatConfigTimeChecks platConfigTimeChecks) {
        if (Objects.nonNull(platConfigTimeChecks) && "1".equals(platConfigTimeChecks.getConfigValue())) {

        }
        return PlatTimeCheckRuleResult.ok();
    }

    @Override
    public String getRuleName() {
        return "is_subject3_in_area";
    }
}
