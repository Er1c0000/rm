package com.ruoyi.chouqian.controller;

import com.ruoyi.chouqian.service.IDrawHomeService;
import com.ruoyi.common.core.domain.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.security.PermitAll;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 抽签Controller
 *
 * @author rena
 * @date 2025-08-09
 */
@RestController
@RequestMapping("/chouqian/home")
@Api(tags = "抽签接口")
public class DrawHomeController {
    @Autowired
    private IDrawHomeService drawHomeService;

    /**
     * 抽签接口
     */
    @PostMapping("/draw")
    @ApiOperation("抽签接口")
    @PermitAll
    public AjaxResult draw(@RequestParam String projectId,@RequestParam Long cid, @RequestParam Integer count) {
        List<Map<String, Object>> result = drawHomeService.draw(projectId,cid, count);
        return AjaxResult.success(result);
    }

    /**
     * 保存接口
     */
    @PostMapping("/save")
    @ApiOperation("保存接口")
    public AjaxResult save(@RequestBody List<Map<String, Object>> result) {
        drawHomeService.save(result);
        return AjaxResult.success();
    }
    /**
     * 补抽接口
     */
    @PostMapping("/supplement")
    @ApiOperation("补抽接口")
    public AjaxResult supplement(@RequestBody Map<String, Object> request) {
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> resu = (List<Map<String, Object>>) request.get("resu");
        Long uId = null;
        Object uIdObj = request.get("uId");
        if (uIdObj instanceof Integer) {
            uId = ((Integer) uIdObj).longValue();
        } else if (uIdObj instanceof Long) {
            uId = (Long) uIdObj;
        }
        Map<String, Object> result = drawHomeService.supplement(resu, uId);
        return AjaxResult.success(result);
    }

}