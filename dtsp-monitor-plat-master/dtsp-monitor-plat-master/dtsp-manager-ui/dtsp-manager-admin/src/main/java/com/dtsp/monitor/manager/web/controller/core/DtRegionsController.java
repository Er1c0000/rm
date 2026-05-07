package com.dtsp.monitor.manager.web.controller.core;

import java.util.List;

import com.alibaba.fastjson.JSON;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.data.system.pub.Vo.DtTraintype;
import com.dtsp.monitor.data.system.pub.Vo.ImageResponse;
import com.dtsp.monitor.data.system.pub.Vo.RestResult;
import com.dtsp.monitor.data.system.pub.domain.DtExamine;
import com.dtsp.monitor.data.system.pub.domain.DtRegions;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChgbasedata;
import com.dtsp.monitor.data.system.pub.service.*;
import com.dtsp.monitor.manager.system.service.ISysDictDataService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import com.dtsp.monitor.base.common.annotation.Log;
import com.dtsp.monitor.base.common.enums.BusinessType;
import org.springframework.stereotype.Controller;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import org.springframework.web.multipart.MultipartFile;

/**
 * 驾校教学区域Controller
 * 
 * @author sh
 * @date 2024-06-24
 */
@Controller
@RequestMapping("/core/regions")
public class DtRegionsController extends BaseController
{
    private String prefix = "core/regions";

    @Autowired
    private IDtRegionsService dtRegionsService;
    @Autowired
    private IDtSchoolService dtSchoolService;
    @Autowired
    private ISysDictDataService sysDictDataService;
    @Autowired
    private ICommonService commonService;
    @Autowired
    private IDtSchoolChgbasedataService dtSchoolChgbasedataService;
    @Autowired
    private ISysDictDataService dictDataService;
    @Autowired
    private IDtJurisdictionService dtJurisdictionService;

    @RequiresPermissions("core:regions:view")
    @GetMapping()
    public String regions()
    {
        return prefix + "/regions";
    }

    /**
     * 查询驾校教学区域列表
     */
    @RequiresPermissions("core:regions:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtRegions dtRegions)
    {
        if(StringUtils.isNotNull(dtRegions.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtRegions.getJurid());
            dtRegions.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtRegions.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtRegions.setSchoolids(schoolids);
        }
        startPage();
        List<DtRegions> list = dtRegionsService.selectDtRegionsList(dtRegions);
        return getDataTable(list);
    }

    /**
     * 导出驾校教学区域列表
     */
    @RequiresPermissions("core:regions:export")
    @Log(title = "导出驾校教学区域列表", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtRegions dtRegions)
    {
        if(StringUtils.isNotNull(dtRegions.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtRegions.getJurid());
            dtRegions.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtRegions.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtRegions.setSchoolids(schoolids);
        }
        List<DtRegions> list = dtRegionsService.selectDtRegionsList(dtRegions);
        ExcelUtil<DtRegions> util = new ExcelUtil<DtRegions>(DtRegions.class);
        return util.exportExcel(list, "驾校教学区域数据");
    }

    /**
     * 新增保存驾校教学区域
     */
    @GetMapping("/add")
    public String add(ModelMap mmap)
    {
        DtSchool dtSchool = new DtSchool();
        List<DtSchool> list = dtSchoolService.selectDtSchoolList(dtSchool);
        mmap.put("schools", list);
        return prefix + "/add";
    }

    /**
     * 新增保存驾校教学区域
     */
    @RequiresPermissions("core:regions:add")
    @Log(title = "新增保存驾校教学区域", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@RequestParam("str") String str, MultipartFile photo)
    {
        DtRegions dtRegions = JSON.parseObject(str, DtRegions.class);
        DtSchool dtSchool = new DtSchool();
        dtSchool.setInscode(dtRegions.getInscode());
        List<DtSchool> list = dtSchoolService.selectDtSchoolList(dtSchool);
        if(list.size() == 1) {
            /*if(null!=photo){
                //上传文件
                RestResult<ImageResponse> result = commonService.uploadImage("27", photo);
                if(result.getErrorcode().equals("000000")){
                    dtRegions.setAlbum(String.valueOf(result.getData().getId()));
                }else{
                    return AjaxResult.error(result.getMessage());
                }
            }*/
            dtRegions.setSchoolName(list.get(0).getSchoolname());
            dtRegions.setCheckStatus(1);
            dtRegions.setSyncStatus(2);
            dtRegions.setSourceType(1);
            dtRegions.setDelstatus(0);
            return toAjax(dtRegionsService.insertDtRegions(dtRegions));
        }else{
            return AjaxResult.error("培训机构编号不存在或不唯一");
        }

    }

    /**
     * 修改驾校教学区域
     */
    @RequiresPermissions("core:regions:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        DtSchool dtSchool = new DtSchool();
        List<DtSchool> list = dtSchoolService.selectDtSchoolList(dtSchool);
        mmap.put("schools", list);
        DtRegions dtRegions = dtRegionsService.selectDtRegionsById(id);
        mmap.put("dtRegions", dtRegions);

        List<DtTraintype> vehicletypes = sysDictDataService.selectTraintype("dt_common_traintype") ;
        String[] vehicletype = dtRegions.getVehicletype().split(",");//准驾车型
        if(vehicletypes.size()>0){
            for (DtTraintype type : vehicletypes) {
                for (String dri : vehicletype) {
                    if(type.getId().equals(dri)){
                        type.setFlag(true);
                        break;
                    }
                }
            }
        }
        mmap.put("vehicletypes", vehicletypes);
        return prefix + "/edit";
    }

    /**
     * 修改保存驾校教学区域
     */
    @RequiresPermissions("core:regions:edit")
    @Log(title = "修改保存驾校教学区域", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@RequestParam("str") String str, MultipartFile photo)
    {
        DtRegions dtRegions = JSON.parseObject(str, DtRegions.class);
        if(null!=photo){
            //上传文件
            RestResult<ImageResponse> result = commonService.uploadImage("27", photo);
            if(result.getErrorcode().equals("000000")){
                dtRegions.setAlbum(String.valueOf(result.getData().getId()));
            }else{
                return AjaxResult.error(result.getMessage());
            }
        }
        return toAjax(dtRegionsService.updateDtRegions(dtRegions));
    }


    @RequiresPermissions("core:regions:updateMapFlag")
    @Log(title = "修改保存驾校教学区域地图", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/editmap")
    @ResponseBody
    public AjaxResult editmap(DtRegions dtRegions)
    {
        //System.out.println(dtRegions);
        //return AjaxResult.success();
        return toAjax(dtRegionsService.editmap(dtRegions));
    }

    /**
     * 删除驾校教学区域
     */
    @RequiresPermissions("core:regions:remove")
    @Log(title = "删除驾校教学区域", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtRegionsService.deleteDtRegionsByIds(ids));
    }

    @RequiresPermissions("core:regions:changeSyncStatus")
    @Log(title = "变更教学区域备案状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeSyncStatus")
    @ResponseBody
    public AjaxResult changeSyncStatus(String ids,Integer syncStatus,String reason)
    {
        return toAjax(commonService.changeSyncStatus("regions",ids,syncStatus,reason));
    }

    @RequiresPermissions("core:regions:changeCheckStatus")
    @Log(title = "变更教学区域审核状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeCheckStatus")
    @ResponseBody
    public AjaxResult changeCheckStatus(String ids,Integer checkStatus,String reason)
    {
        return toAjax(commonService.changeCheckStatus("regions",ids,checkStatus,reason));
    }

    @RequiresPermissions("core:regions:syncStatusView")
    @GetMapping("/syncStatusView")
    public String syncStatusView()
    {
        return prefix + "/syncStatusView";
    }

    @RequiresPermissions("core:regions:checkStatusView")
    @GetMapping("/checkStatusView")
    public String checkStatusView()
    {
        return prefix + "/checkStatusView";
    }

    @GetMapping("/dtl/{id}")
    public String dtl(@PathVariable("id") Long id,ModelMap mmap)
    {
        DtRegions dtRegions = dtRegionsService.selectDtRegionsById(id);
        if(StringUtils.isEmpty(dtRegions.getSeq()) || StringUtils.isNull(dtRegions.getSeq())){
            dtRegions.setSeq("0");
        }
        mmap.put("dtRegions", dtRegions);

        /*String typevalue = dictDataService.selectDictLabel("dt_regions_type", String.valueOf(dtRegions.getType()));
        dtRegions.setTypevalue(typevalue);

        String siteTypevalue = dictDataService.selectDictLabel("dt_regions_sitetype", String.valueOf(dtRegions.getSiteType()));
        dtRegions.setSiteTypevalue(siteTypevalue);

        String syncstatusvalue = dictDataService.selectDictLabel("dt_common_syncstatus", String.valueOf(dtRegions.getSyncStatus()));
        dtRegions.setSyncStatusvalue(syncstatusvalue);

        String checkstatusvalue = dictDataService.selectDictLabel("dt_common_checkstatus", String.valueOf(dtRegions.getCheckStatus()));
        dtRegions.setCheckStatusvalue(checkstatusvalue);

        String sourcetypevalue = dictDataService.selectDictLabel("dt_common_sourcetype", String.valueOf(dtRegions.getSourceType()));
        dtRegions.setSourceTypevalue(sourcetypevalue);

        String delstatusvalue = dictDataService.selectDictLabel("dt_common_delstatus", String.valueOf(dtRegions.getDelstatus()));
        dtRegions.setDelstatusvalue(delstatusvalue);*/

        /*DtSchoolChgbasedata data = new DtSchoolChgbasedata();
        data.setChgtype("reg");
        data.setBasecode(dtRegions.getSeq());
        List<DtSchoolChgbasedata> chgs = dtSchoolChgbasedataService.selectDtSchoolChgbasedataList(data);
        mmap.put("chgs", chgs);*/
        return prefix + "/dtl";
    }


    @GetMapping("/updateMap/{id}")
    public String updateMap(@PathVariable("id") Long id,ModelMap mmap)
    {
        DtRegions dtRegions = dtRegionsService.selectDtRegionsById(id);
        if(StringUtils.isEmpty(dtRegions.getSeq()) || StringUtils.isNull(dtRegions.getSeq())){
            dtRegions.setSeq("0");
        }
        mmap.put("dtRegions", dtRegions);

        return prefix + "/updateMap";
    }
}
