package top.rangming.dt.module.dt.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import top.rangming.dt.module.dt.vo.SchoolSaveReqVO;

@FeignClient(name = "dt-server")
public interface SchoolApi {
    // 声明要调用的方法
    @PostMapping ("/admin-api/dt/schoolApi/updateRegister")
    String updateSchool_Register(@RequestParam("creditcode") String creditcode,
                               @RequestParam("syncStatus") Integer syncStatus);

    @GetMapping("/admin-api/dt/schoolApi/existsByCreditCode")
    boolean existsByCreditCode(@RequestParam("creditcode") String creditcode);

    @PostMapping("/admin-api/dt/schoolApi/saveSchool")
    String saveSchool(@RequestBody SchoolSaveReqVO schoolSaveVO);
}
