package com.dtsp.monitor.manager.web.controller.core;

import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.data.system.pub.Vo.student.DtSchoolStatusTotalVo;
import com.dtsp.monitor.data.system.pub.Vo.student.DtSchoolStuTotalVo;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.service.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * 统计
 *
 * @author sh
 * @date 2024-06-24
 */
@Controller
@RequestMapping("/core/statistics")
public class StatisticsController extends BaseController {
    private static final Logger logger = LoggerFactory.getLogger(StatisticsController.class);
    private String prefix = "core/statistics";
    @Autowired
    private IDtJurisdictionService dtJurisdictionService;
    @Autowired
    private IDtSchoolService dtSchoolService;
    @Autowired
    private IDtCarService dtCarService;
    @Autowired
    private IDtCoachService dtCoachService;
    @Autowired
    private IDtStudentService dtStudentService;

    /**************驾校信息统计***************/
    @RequiresPermissions("core:statistics:schoolTotal")
    @GetMapping("/schoolTotal")
    public String schoolTotal(ModelMap mmap) {
        return prefix + "/schoolTotal";
    }

    /**
     * 查询培训机构，即驾校列表
     */
    @RequiresPermissions("core:statistics:schoolTotal")
    @PostMapping("/schoolTotalList")
    @ResponseBody
    public TableDataInfo schoolTotalList(DtSchool dtSchool)
    {
        if(StringUtils.isNotNull(dtSchool.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtSchool.getJurid());
            dtSchool.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtSchool.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtSchool.setSchoolids(schoolids);
        }
        startPage();
        List<DtSchool> list = dtSchoolService.selectDtSchoolList(dtSchool);
        return getDataTable(list);
    }

    /**************学员信息统计***************/
    @RequiresPermissions("core:statistics:studentTotal")
    @GetMapping("/studentTotal")
    public String studentTotal(ModelMap mmap) {
        return prefix + "/studentTotal";
    }

    /**
     * 查询培训机构，即驾校列表
     */
    @RequiresPermissions("core:statistics:studentTotal")
    @PostMapping("/studentTotalList")
    @ResponseBody
    public TableDataInfo studentTotalList(DtSchool dtSchool)
    {
        if(StringUtils.isNotNull(dtSchool.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtSchool.getJurid());
            dtSchool.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtSchool.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtSchool.setSchoolids(schoolids);
        }
        startPage();
        List<DtSchoolStuTotalVo> list = dtSchoolService.selectDtSchoolStuList(dtSchool);
        return getDataTable(list);
    }




    /**************机构状态统计***************/
    @RequiresPermissions("core:statistics:schoolStatusTotal")
    @GetMapping("/schoolStatusTotal")
    public String schoolStatusTotal(ModelMap mmap) {
        return prefix + "/schoolStatusTotal";
    }

    /**
     * 查询培训机构，即驾校列表
     */
    @RequiresPermissions("core:statistics:schoolStatusTotal")
    @PostMapping("/schoolStatusTotalList")
    @ResponseBody
    public TableDataInfo schoolStatusTotalList(DtSchool dtSchool)
    {
        if(StringUtils.isNotNull(dtSchool.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtSchool.getJurid());
            dtSchool.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtSchool.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtSchool.setSchoolids(schoolids);
        }
        startPage();
        List<DtSchoolStatusTotalVo> list = dtSchoolService.selectDtSchoolStatusList(dtSchool);
        return getDataTable(list);
    }


}
