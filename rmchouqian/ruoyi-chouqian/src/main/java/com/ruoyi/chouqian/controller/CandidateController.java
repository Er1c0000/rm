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
import com.ruoyi.chouqian.domain.Candidate;
import com.ruoyi.chouqian.service.ICandidateService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 候选人Controller
 * 
 * @author rena
 * @date 2025-09-17
 */
@RestController
@RequestMapping("/chouqian/candidate")
public class CandidateController extends BaseController
{
    @Autowired
    private ICandidateService candidateService;

    /**
     * 查询候选人列表
     */
    @PreAuthorize("@ss.hasPermi('chouqian:candidate:list')")
    @GetMapping("/list")
    public TableDataInfo list(Candidate candidate)
    {
        startPage();
        List<Candidate> list = candidateService.selectCandidateList(candidate);
        return getDataTable(list);
    }

    /**
     * 导出候选人列表
     */
    @PreAuthorize("@ss.hasPermi('chouqian:candidate:export')")
    @Log(title = "候选人", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Candidate candidate)
    {
        List<Candidate> list = candidateService.selectCandidateList(candidate);
        ExcelUtil<Candidate> util = new ExcelUtil<Candidate>(Candidate.class);
        util.exportExcel(response, list, "候选人数据");
    }

    /**
     * 获取候选人详细信息
     */
    @PreAuthorize("@ss.hasPermi('chouqian:candidate:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(candidateService.selectCandidateById(id));
    }

    /**
     * 新增候选人
     */
    @PreAuthorize("@ss.hasPermi('chouqian:candidate:add')")
    @Log(title = "候选人", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Candidate candidate)
    {
        return toAjax(candidateService.insertCandidate(candidate));
    }

    /**
     * 修改候选人
     */
    @PreAuthorize("@ss.hasPermi('chouqian:candidate:edit')")
    @Log(title = "候选人", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Candidate candidate)
    {
        return toAjax(candidateService.updateCandidate(candidate));
    }

    /**
     * 删除候选人
     */
    @PreAuthorize("@ss.hasPermi('chouqian:candidate:remove')")
    @Log(title = "候选人", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(candidateService.deleteCandidateByIds(ids));
    }
}
