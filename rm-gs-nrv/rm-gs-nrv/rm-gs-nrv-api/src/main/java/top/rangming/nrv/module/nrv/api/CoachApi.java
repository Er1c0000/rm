package top.rangming.nrv.module.nrv.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
@FeignClient(name = "nrv-server")
public interface CoachApi {
    @PostMapping("/admin-api/nrv/coachApi/updateRegister")
    String updateCoach_Register(@RequestParam("id") Integer id,
                              @RequestParam("syncStatus") Integer syncStatus);
}
