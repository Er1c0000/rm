package com.ruoyi.chouqian.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.chouqian.domain.DrawResult;
import com.ruoyi.chouqian.service.IDrawResultService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 抽签结果记录Controller
 * 
 * @author rena
 * @date 2025-09-17
 */
@RestController
@RequestMapping("/chouqian/result")
public class DrawResultController extends BaseController
{
    @Autowired
    private IDrawResultService drawResultService;

    /**
     * 查询抽签结果记录列表
     */
    @PreAuthorize("@ss.hasPermi('chouqian:result:list')")
    @GetMapping("/list")
    public TableDataInfo list(DrawResult drawResult)
    {
        startPage();
        List<DrawResult> list = drawResultService.selectDrawResultList(drawResult);
        return getDataTable(list);
    }

    /**
     * 导出抽签结果记录列表
     */
    @PreAuthorize("@ss.hasPermi('chouqian:result:export')")
    @Log(title = "抽签结果记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DrawResult drawResult)
    {
        List<DrawResult> list = drawResultService.selectDrawResultList(drawResult);
        ExcelUtil<DrawResult> util = new ExcelUtil<DrawResult>(DrawResult.class);
        util.exportExcel(response, list, "抽签结果记录数据");
    }

    /**
     * 获取抽签结果记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('chouqian:result:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(drawResultService.selectDrawResultById(id));
    }

    /**
     * 新增抽签结果记录
     */
    @PreAuthorize("@ss.hasPermi('chouqian:result:add')")
    @Log(title = "抽签结果记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DrawResult drawResult)
    {
        return toAjax(drawResultService.insertDrawResult(drawResult));
    }

    /**
     * 修改抽签结果记录
     */
    @PreAuthorize("@ss.hasPermi('chouqian:result:edit')")
    @Log(title = "抽签结果记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DrawResult drawResult)
    {
        return toAjax(drawResultService.updateDrawResult(drawResult));
    }

    /**
     * 删除抽签结果记录
     */
    @PreAuthorize("@ss.hasPermi('chouqian:result:remove')")
    @Log(title = "抽签结果记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(drawResultService.deleteDrawResultByIds(ids));
    }
}
