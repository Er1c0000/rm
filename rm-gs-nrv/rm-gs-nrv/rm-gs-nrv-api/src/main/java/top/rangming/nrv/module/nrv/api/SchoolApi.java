package top.rangming.nrv.module.nrv.api;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "nrv-server")
public interface SchoolApi {
    // 声明要调用的方法
    @PostMapping ("/admin-api/nrv/schoolApi/updateRegister")
    String updateSchool_Register(@RequestParam("id") Integer id,
                               @RequestParam("syncStatus") Integer syncStatus);

}
