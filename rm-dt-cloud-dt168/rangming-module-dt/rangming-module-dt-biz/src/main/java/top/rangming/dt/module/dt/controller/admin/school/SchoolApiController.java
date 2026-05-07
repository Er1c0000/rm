package top.rangming.dt.module.dt.controller.admin.school;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import top.rangming.dt.module.dt.api.SchoolApiServiceImpl;
import top.rangming.dt.module.dt.controller.admin.school.vo.SchoolSaveReqVO;

import javax.annotation.Resource;
@Slf4j
@RestController
@RequestMapping("/dt168/schoolApi")
public class SchoolApiController {
    @Resource
    private SchoolApiServiceImpl schoolApiService;

    @PostMapping("/updateRegister")
    public String updateSchoolRegister(@RequestParam("creditcode") String creditcode,
                                       @RequestParam("syncStatus") Integer syncStatus) {
        log.info("收到更新请求：schoolname = {}, syncStatus = {}",creditcode, syncStatus);
        schoolApiService.updateSchool_Register(creditcode, syncStatus);
        log.info("跨模块调用成功，监听器，成功调用dt模块");
        return "OK";
    }

    @GetMapping("/existsByCreditCode")
    public boolean existsByCreditCode(@RequestParam("creditcode") String creditcode) {
        log.info("收到查询请求：creditcode = {}", creditcode);
        return schoolApiService.existsByCreditCode(creditcode);
    }

    @PostMapping("/saveSchool")
    public String saveSchool(@RequestBody SchoolSaveReqVO schoolSaveVO) {
        log.info("收到保存驾校请求：{}", schoolSaveVO);
        schoolApiService.saveSchool(schoolSaveVO);
        log.info("学校信息保存成功");
        return "OK";
    }


}
