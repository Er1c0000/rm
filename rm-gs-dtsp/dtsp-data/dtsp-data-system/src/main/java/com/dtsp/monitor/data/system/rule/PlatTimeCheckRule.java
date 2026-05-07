package com.dtsp.monitor.data.system.rule;

import com.dtsp.monitor.data.system.pub.domain.DtPlatConfigTimeChecks;
import com.dtsp.monitor.data.system.pub.domain.DtTeachRecorddtl;
import com.dtsp.monitor.data.system.rule.result.PlatTimeCheckRuleResult;

/**
 * @Description TODO    学时校验规则接口
 * @Author 闵立雄
 * @Date 2024/10/27 下午3:57
 * @Version 1.0
 */
public interface PlatTimeCheckRule {

    /**
     * 规则校验
     * @return
     */
    PlatTimeCheckRuleResult checkTimeRule(DtTeachRecorddtl dtl, DtPlatConfigTimeChecks platConfigTimeChecks);

    /**
     * 规则名称
     * @return
     */
    String getRuleName();

}
