package top.rangming.dt.module.dt.controller.admin.coursewares;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import top.rangming.dt.framework.common.pojo.CommonResult;
import top.rangming.dt.module.dt.controller.admin.coursewares.vo.WaresDTO;
import top.rangming.dt.module.dt.util.Invoker;

import javax.annotation.security.PermitAll;

import static top.rangming.dt.framework.common.pojo.CommonResult.success;


@Tag(name = "管理后台 - 商品班型")
@RestController
@RequestMapping("/dt168/wares")
@Validated
@Slf4j
public class WaresController {

    @PostMapping("/save")
    @ResponseBody
    @PermitAll
    public CommonResult<Boolean> savaWares(@RequestBody WaresDTO waresDTO) throws Exception {
        return success(Invoker.invokeWares(waresDTO));
    }

}