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
import com.ruoyi.chouqian.domain.CandiCate;
import com.ruoyi.chouqian.service.ICandiCateService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 候选人类别Controller
 * 
 * @author rena
 * @date 2025-09-17
 */
@RestController
@RequestMapping("/chouqian/cate")
public class CandiCateController extends BaseController
{
    @Autowired
    private ICandiCateService candiCateService;

    /**
     * 查询候选人类别列表
     */
    @PreAuthorize("@ss.hasPermi('chouqian:cate:list')")
    @GetMapping("/list")
    public TableDataInfo list(CandiCate candiCate)
    {
        startPage();
        List<CandiCate> list = candiCateService.selectCandiCateList(candiCate);
        return getDataTable(list);
    }

    /**
     * 导出候选人类别列表
     */
    @PreAuthorize("@ss.hasPermi('chouqian:cate:export')")
    @Log(title = "候选人类别", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CandiCate candiCate)
    {
        List<CandiCate> list = candiCateService.selectCandiCateList(candiCate);
        ExcelUtil<CandiCate> util = new ExcelUtil<CandiCate>(CandiCate.class);
        util.exportExcel(response, list, "候选人类别数据");
    }

    /**
     * 获取候选人类别详细信息
     */
    @PreAuthorize("@ss.hasPermi('chouqian:cate:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(candiCateService.selectCandiCateById(id));
    }

    /**
     * 新增候选人类别
     */
    @PreAuthorize("@ss.hasPermi('chouqian:cate:add')")
    @Log(title = "候选人类别", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CandiCate candiCate)
    {
        return toAjax(candiCateService.insertCandiCate(candiCate));
    }

    /**
     * 修改候选人类别
     */
    @PreAuthorize("@ss.hasPermi('chouqian:cate:edit')")
    @Log(title = "候选人类别", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CandiCate candiCate)
    {
        return toAjax(candiCateService.updateCandiCate(candiCate));
    }

    /**
     * 删除候选人类别
     */
    @PreAuthorize("@ss.hasPermi('chouqian:cate:remove')")
    @Log(title = "候选人类别", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(candiCateService.deleteCandiCateByIds(ids));
    }
}
