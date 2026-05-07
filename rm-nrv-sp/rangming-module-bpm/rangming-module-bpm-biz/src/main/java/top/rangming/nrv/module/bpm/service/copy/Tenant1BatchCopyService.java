package top.rangming.nrv.module.bpm.service.copy;

import java.util.List;

public interface Tenant1BatchCopyService {
    void batchCopyProcess(List<String> processDefIds, List<String> targetTenants, String operator,Long contactUserId);
    void batchCopyForm(List<Long> formIds, List<String> targetTenants, String operator);
}