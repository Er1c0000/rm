package com.ruoyi.chouqian.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.chouqian.domain.DrawCandidate;
import com.ruoyi.chouqian.service.IDrawCandidateService;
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
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 已抽中候选人Controller
 * 
 * @author ruoyi
 * @date 2025-09-17
 */
@RestController
@RequestMapping("/system/candidate")
public class DrawCandidateController extends BaseController
{
    @Autowired
    private IDrawCandidateService drawCandidateService;

    /**
     * 查询已抽中候选人列表
     */
    @PreAuthorize("@ss.hasPermi('system:candidate:list')")
    @GetMapping("/list")
    public TableDataInfo list(DrawCandidate drawCandidate)
    {
        startPage();
        List<DrawCandidate> list = drawCandidateService.selectDrawCandidateList(drawCandidate);
        return getDataTable(list);
    }

    /**
     * 导出已抽中候选人列表
     */
    @PreAuthorize("@ss.hasPermi('system:candidate:export')")
    @Log(title = "已抽中候选人", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DrawCandidate drawCandidate)
    {
        List<DrawCandidate> list = drawCandidateService.selectDrawCandidateList(drawCandidate);
        ExcelUtil<DrawCandidate> util = new ExcelUtil<DrawCandidate>(DrawCandidate.class);
        util.exportExcel(response, list, "已抽中候选人数据");
    }

    /**
     * 获取已抽中候选人详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:candidate:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(drawCandidateService.selectDrawCandidateById(id));
    }

    /**
     * 新增已抽中候选人
     */
    @PreAuthorize("@ss.hasPermi('system:candidate:add')")
    @Log(title = "已抽中候选人", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DrawCandidate drawCandidate)
    {
        return toAjax(drawCandidateService.insertDrawCandidate(drawCandidate));
    }

    /**
     * 修改已抽中候选人
     */
    @PreAuthorize("@ss.hasPermi('system:candidate:edit')")
    @Log(title = "已抽中候选人", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DrawCandidate drawCandidate)
    {
        return toAjax(drawCandidateService.updateDrawCandidate(drawCandidate));
    }

    /**
     * 删除已抽中候选人
     */
    @PreAuthorize("@ss.hasPermi('system:candidate:remove')")
    @Log(title = "已抽中候选人", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(drawCandidateService.deleteDrawCandidateByIds(ids));
    }
}
