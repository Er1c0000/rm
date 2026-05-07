package com.dtsp.monitor.data.system.rule.result;

import lombok.Data;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/10/27 下午3:59
 * @Version 1.0
 */
@Data
public class PlatTimeCheckRuleResult {
    /**
     * 是否校验通过
     */
    private boolean result = false;

    /**
     * 不通过原因
     */
    private String errorMsg;
    
    
    public static PlatTimeCheckRuleResult ok(){
        PlatTimeCheckRuleResult result = new PlatTimeCheckRuleResult();
        result.setResult(true);
        return result;
    }

    public static PlatTimeCheckRuleResult fail(String errorMsg){
        PlatTimeCheckRuleResult result = new PlatTimeCheckRuleResult();
        result.setResult(false);
        result.setErrorMsg(errorMsg);
        return result;
    }



}
