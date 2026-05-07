package com.dtsp.monitor.manager.web.controller.monitor;

import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.data.system.pub.domain.SysOperLog;
import com.dtsp.monitor.manager.system.service.ISysOperLogService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 操作日志记录
 * 
 * @author sh
 */
@Controller
@RequestMapping("/monitor/operBusilog")
public class SysOperBuislogController extends BaseController
{
    private String prefix = "monitor/operlog";

    @Autowired
    private ISysOperLogService operLogService;

    @RequiresPermissions("monitor:operBusilog:view")
    @GetMapping()
    public String operlog()
    {
        return prefix + "/operBusilog";
    }

    @RequiresPermissions("monitor:operBusilog:list")
    @PostMapping("/busiList")
    @ResponseBody
    public TableDataInfo list(SysOperLog operLog)
    {
        startPage();
        operLog.setLogLevel(LogLevel.BUSINESS.name());
        List<SysOperLog> list = operLogService.selectOperLogList(operLog);
        return getDataTable(list);
    }

    @RequiresPermissions("monitor:operBusilog:detail")
    @GetMapping("/detail/{operId}")
    public String detail(@PathVariable("operId") Long operId, ModelMap mmap)
    {
        mmap.put("operLog", operLogService.selectOperLogById(operId));
        return prefix + "/detail";
    }
    
}
