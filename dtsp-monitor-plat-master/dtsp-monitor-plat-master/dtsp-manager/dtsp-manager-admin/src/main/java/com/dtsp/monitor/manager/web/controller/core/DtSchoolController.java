package com.dtsp.monitor.manager.web.controller.core;

import com.alibaba.fastjson.JSON;
import com.dtsp.monitor.base.common.annotation.Log;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.core.domain.Ztree;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;
import com.dtsp.monitor.base.common.enums.BusinessType;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.data.system.pub.Vo.DtTraintype;
import com.dtsp.monitor.data.system.pub.Vo.ImageResponse;
import com.dtsp.monitor.data.system.pub.Vo.RestResult;
import com.dtsp.monitor.data.system.pub.domain.*;
import com.dtsp.monitor.data.system.pub.service.*;
import com.dtsp.monitor.manager.system.service.ISysDictDataService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.security.PermitAll;
import java.util.List;

/**
 * 培训机构，即驾校Controller
 * 
 * @author sh
 * @date 2024-06-24
 */
@Controller
@RequestMapping("/core/school")
public class DtSchoolController extends BaseController
{
    private String prefix = "core/school";
    @Autowired
    private IDtSchoolService dtSchoolService;
    @Autowired
    private IDtCityService dtCityService;
    @Autowired
    private ISysDictDataService sysDictDataService;
    @Autowired
    private ICommonService commonService;
    @Autowired
    private IDtSchoolChgService dtSchoolChgService;
    @Autowired
    private ISysDictDataService dictDataService;
    @Autowired
    private IDtJurisdictionService dtJurisdictionService;

    @RequiresPermissions("core:school:view")
    @GetMapping()
    public String school()
    {

        return prefix + "/school";
    }

    /**
     * 选择城市代码树
     */
    @GetMapping(value = { "/selectDistrictTree/{code}", "/selectDistrictTree/" })
    public String selectCityTree(@PathVariable(value = "code", required = false) String code, ModelMap mmap)
    {
        if (StringUtils.isNotNull(code))
        {
            mmap.put("dtCity", dtCityService.getCityByCode(code));
        }
        return "core/city/districtTree";
    }

    /**
     * 加载城市代码树列表
     */
    @GetMapping("/districtTreeData")
    @ResponseBody
    public List<Ztree> districtTreeData()
    {
        List<Ztree> ztrees = dtSchoolService.selectDistrictTree();
        return ztrees;
    }

    /**
     * 查询培训机构，即驾校列表
     */
    @RequiresPermissions("core:school:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtSchool dtSchool)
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

    /**
     * 导出培训机构，即驾校列表
     */
    @RequiresPermissions("core:school:export")
    @Log(title = "导出培训机构", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtSchool dtSchool)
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
        List<DtSchool> list = dtSchoolService.selectDtSchoolList(dtSchool);
        ExcelUtil<DtSchool> util = new ExcelUtil<DtSchool>(DtSchool.class);
        return util.exportExcel(list, "培训机构数据");
    }

    /**
     * 新增培训机构，即驾校
     */
    @GetMapping("/add")
    public String add(ModelMap mmap)
    {
        DtCity dtCity = new DtCity();
        dtCity.setCitylevel(1L);
        mmap.put("citys", dtCityService.selectDtCityList(dtCity));
        DtJurisdiction dtJurisdiction = new DtJurisdiction();
        List<DtJurisdiction> list = dtJurisdictionService.selectDtJurisdictionList(dtJurisdiction);
        mmap.put("jurs", list);
        return prefix + "/add";
    }

    /**
     * 新增保存培训机构，即驾校
     */
    @RequiresPermissions("core:school:add")
    @Log(title = "新增保存培训机构", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@RequestParam("str") String str, MultipartFile photo)
    {
        DtSchool dtSchool = JSON.parseObject(str, DtSchool.class);
        if(null!=photo){
            //上传文件
            RestResult<ImageResponse> result = commonService.uploadImage("28", photo);
            if(result.getErrorcode().equals("000000")){
                dtSchool.setAlbum(String.valueOf(result.getData().getId()));
            }else{
                return AjaxResult.error(result.getMessage());
            }
        }
        dtSchool.setBusistatus(1);
        dtSchool.setReputationLevel(0);
        dtSchool.setReputationStatus(0);
        dtSchool.setSyncStatus(2);
        dtSchool.setCheckStatus(1);
        dtSchool.setBlackStatus(0);
        return toAjax(dtSchoolService.insertDtSchool(dtSchool));
    }

    /**
     * 修改培训机构，即驾校
     */
    @RequiresPermissions("core:school:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtJurisdiction dtJurisdiction = new DtJurisdiction();
        List<DtJurisdiction> list = dtJurisdictionService.selectDtJurisdictionList(dtJurisdiction);
        mmap.put("jurs", list);

        DtSchool dtSchool = dtSchoolService.selectDtSchoolById(id);

        DtCity dtCity = new DtCity();
        dtCity.setCitylevel(1L);
        mmap.put("provinces", dtCityService.selectDtCityList(dtCity));
        DtCity city = new DtCity();
        city.setParentCode(dtSchool.getProvince());
        mmap.put("citys", dtCityService.selectDtCityList(city));
        DtCity district = new DtCity();
        district.setParentCode(dtSchool.getCity());
        mmap.put("districts", dtCityService.selectDtCityList(district));
        List<DtTraintype> types = sysDictDataService.selectTraintype("dt_common_traintype") ;
        String[] busis = dtSchool.getBusiscope().split(",");
        if(types.size()>0){
            for (DtTraintype type : types) {
                for (String busi : busis) {
                    if(type.getId().equals(busi)){
                        type.setFlag(true);
                        break;
                    }
                }
            }
        }
        mmap.put("types", types);
        mmap.put("dtSchool", dtSchool);
        return prefix + "/edit";
    }

    /**
     * 修改保存培训机构，即驾校
     */
    @RequiresPermissions("core:school:edit")
    @Log(title = "修改保存培训机构", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@RequestParam("str") String str, MultipartFile photo)
    {
        DtSchool dtSchool = JSON.parseObject(str, DtSchool.class);
        if(null!=photo){
            //上传文件
            RestResult<ImageResponse> result = commonService.uploadImage("28", photo);
            if(result.getErrorcode().equals("000000")){
                dtSchool.setAlbum(String.valueOf(result.getData().getId()));
            }else{
                return AjaxResult.error(result.getMessage());
            }
        }
        return toAjax(dtSchoolService.updateDtSchool(dtSchool));
    }

    /**
     * 删除培训机构，即驾校
     */
    @RequiresPermissions("core:school:remove")
    @Log(title = "删除培训机构", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtSchoolService.deleteDtSchoolByIds(ids));
    }

    @RequiresPermissions("core:school:changeSyncStatus")
    @Log(title = "变更机构备案状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeSyncStatus")
    @ResponseBody
    public AjaxResult changeSyncStatus(String ids,Integer syncStatus,String reason)
    {
        return toAjax(commonService.changeSyncStatus("school",ids,syncStatus,reason));
    }

    @RequiresPermissions("core:school:changeCheckStatus")
    @Log(title = "变更机构审核状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeCheckStatus")
    @ResponseBody
    public AjaxResult changeCheckStatus(String ids,Integer checkStatus,String reason)
    {
        return toAjax(commonService.changeCheckStatus("school",ids,checkStatus,reason));
    }

    @RequiresPermissions("core:school:changeBlackStatus")
    @Log(title = "变更机构拉黑状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeBlackStatus")
    @ResponseBody
    public AjaxResult changeBlackStatus(String ids,Integer blackStatus,String reason)
    {
        return toAjax(commonService.changeBlackStatus("school",ids,blackStatus,reason));
    }

    @RequiresPermissions("core:school:syncStatusView")
    @GetMapping("/syncStatusView")
    public String syncStatusView()
    {
        return prefix + "/syncStatusView";
    }

    @RequiresPermissions("core:school:checkStatusView")
    @GetMapping("/checkStatusView")
    public String checkStatusView()
    {
        return prefix + "/checkStatusView";
    }

    @RequiresPermissions("core:school:blackStatusView")
    @GetMapping("/blackStatusView")
    public String blackStatusView()
    {
        return prefix + "/blackStatusView";
    }

    @GetMapping("/schooldtl/{id}")
    public String schooldtl(@PathVariable("id") Long id,ModelMap mmap)
    {
        DtSchool dtSchool = dtSchoolService.selectDtSchoolById(id);

        /*String syncstatusvalue = dictDataService.selectDictLabel("dt_common_syncstatus", String.valueOf(dtSchool.getSyncStatus()));
        dtSchool.setSyncStatusvalue(syncstatusvalue);

        String checkstatusvalue = dictDataService.selectDictLabel("dt_common_checkstatus", String.valueOf(dtSchool.getCheckStatus()));
        dtSchool.setCheckStatusvalue(checkstatusvalue);

        String busistatusvalue = dictDataService.selectDictLabel("dt_school_busistatus", String.valueOf(dtSchool.getBusistatus()));
        dtSchool.setBusistatusvalue(busistatusvalue);

        String schoollevelvalue = dictDataService.selectDictLabel("dt_school_schoollevel", String.valueOf(dtSchool.getSchoollevel()));
        dtSchool.setSchoollevelvalue(schoollevelvalue);

        String reputationlevelvalue = dictDataService.selectDictLabel("dt_common_reputationlevel", String.valueOf(dtSchool.getReputationLevel()));
        dtSchool.setReputationLevelvalue(reputationlevelvalue);

        String reputationstatusvalue = dictDataService.selectDictLabel("dt_common_reputationstatus", String.valueOf(dtSchool.getReputationStatus()));
        dtSchool.setReputationStatusvalue(reputationstatusvalue);

        String blackstatusvalue = dictDataService.selectDictLabel("dt_common_blackstatus", String.valueOf(dtSchool.getBlackStatus()));
        dtSchool.setBlackStatusvalue(blackstatusvalue);*/

        DtCity dtCity = new DtCity();
        dtCity.setCode(dtSchool.getProvince());
        List<DtCity> p = dtCityService.selectDtCityList(dtCity);

        DtCity city = new DtCity();
        city.setCode(dtSchool.getCity());
        List<DtCity> c = dtCityService.selectDtCityList(city);
        DtCity district = new DtCity();
        district.setCode(dtSchool.getDistrict());
        List<DtCity> d = dtCityService.selectDtCityList(district);
        String areaname = "";
        if(!p.isEmpty() && !c.isEmpty() && !d.isEmpty()){
            areaname = p.get(0).getName()+"/"+c.get(0).getName()+"/"+d.get(0).getName();
        }
        if(!p.isEmpty() && !c.isEmpty() && d.isEmpty()){
            areaname = p.get(0).getName()+"/"+c.get(0).getName();
        }
        if(!p.isEmpty() && c.isEmpty() && d.isEmpty()){
            areaname = p.get(0).getName();
        }
        dtSchool.setAreaname(areaname);
        /*List<DtTraintype> types = sysDictDataService.selectTraintype("dt_common_traintype") ;
        String[] busis = dtSchool.getBusiscope().split(",");
        if(types.size()>0){
            for (DtTraintype type : types) {
                for (String busi : busis) {
                    if(type.getId().equals(busi)){
                        type.setFlag(true);
                        break;
                    }
                }
            }
        }*/
        /*DtSchoolChg chg = new DtSchoolChg();
        chg.setInscode(dtSchool.getInscode());
        List<DtSchoolChg> chgs = dtSchoolChgService.selectDtSchoolChgList(chg);
        mmap.put("chgs", chgs);*/

        mmap.put("todaycnt", 1);
        mmap.put("weekcnt", 7);
        mmap.put("mouthcnt", 30);
        mmap.put("yearcnt", 365);

        mmap.put("todayEndcnt", 1);
        mmap.put("weekEndcnt", 7);
        mmap.put("mouthEndcnt", 30);
        mmap.put("yearEndcnt", 365);

        mmap.put("stunum", 1000);
        //mmap.put("types", types);
        mmap.put("dtSchool", dtSchool);

        return prefix + "/dtl";
    }

    @RequiresPermissions("core:school:edit")
    @Log(title = "变更机构营业状态", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeStatus")
    @ResponseBody
    public AjaxResult changeStatus(String ids,Integer status)
    {
        return toAjax(dtSchoolService.changeStatus(ids,status));
    }

    @RequiresPermissions("core:school:edit")
    @Log(title = "变更机构营业状态", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeBusistatus")
    @ResponseBody
    public AjaxResult changeBusistatus(String ids,Integer busistatus,String reason)
    {
        /*return toAjax(dtSchoolService.changeStatus(ids,status));*/
        return toAjax(commonService.changeBusistatus("school",ids,busistatus,reason));

    }

    @GetMapping("/userSchoolTreeData")
    @ResponseBody
    public List<Ztree> userSchoolTreeData(DtSchool school)
    {
        List<Ztree> ztrees = dtSchoolService.userSchoolTreeData(school);
        return ztrees;
    }
}
