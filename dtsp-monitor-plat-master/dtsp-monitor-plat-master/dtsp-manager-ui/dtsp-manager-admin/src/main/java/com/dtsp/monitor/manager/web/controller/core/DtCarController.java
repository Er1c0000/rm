package com.dtsp.monitor.manager.web.controller.core;

import com.alibaba.fastjson.JSON;
import com.dtsp.monitor.base.common.annotation.Log;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;
import com.dtsp.monitor.base.common.enums.BusinessType;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.data.system.pub.Vo.DtTraintype;
import com.dtsp.monitor.data.system.pub.Vo.ImageResponse;
import com.dtsp.monitor.data.system.pub.Vo.RestResult;
import com.dtsp.monitor.data.system.pub.domain.DtCar;
import com.dtsp.monitor.data.system.pub.domain.DtFile;
import com.dtsp.monitor.data.system.pub.domain.DtSchool;
import com.dtsp.monitor.data.system.pub.service.*;
import com.dtsp.monitor.manager.system.service.ISysDictDataService;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 车辆信息Controller
 * 
 * @author sh
 * @date 2024-06-24
 */
@Controller
@RequestMapping("/core/car")
@Slf4j
public class DtCarController extends BaseController
{
    private String prefix = "core/car";

    @Autowired
    private IDtCarService dtCarService;
    @Autowired
    private IDtSchoolService dtSchoolService;
    @Autowired
    private ISysDictDataService sysDictDataService;
    @Autowired
    private ICommonService commonService;
    @Autowired
    private IDtJurisdictionService dtJurisdictionService;
    @Autowired
    private IDtFileService dtFileService;

    @RequiresPermissions("core:car:view")
    @GetMapping()
    public String car()
    {
        return prefix + "/car";
    }


    /**
     * 查询车辆信息列表
     */
    @RequiresPermissions("core:car:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtCar dtCar)
    {
        if(StringUtils.isNotNull(dtCar.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtCar.getJurid());
            dtCar.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtCar.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtCar.setSchoolids(schoolids);
        }
        startPage();
        List<DtCar> list = dtCarService.selectDtCarList(dtCar);
        return getDataTable(list);
    }


    /**
     * 导出车辆信息列表
     */
    @RequiresPermissions("core:car:export")
    @Log(title = "导出车辆信息列表", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtCar dtCar)
    {
        if(StringUtils.isNotNull(dtCar.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtCar.getJurid());
            dtCar.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtCar.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtCar.setSchoolids(schoolids);
        }
        List<DtCar> list = dtCarService.selectDtCarList(dtCar);
        ExcelUtil<DtCar> util = new ExcelUtil<DtCar>(DtCar.class);
        return util.exportExcel(list, "车辆信息数据");
    }

    /**
     * 详情
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") Integer id, ModelMap mmap) {
        DtCar car = dtCarService.selectDtCarById(id);
        //转入转出证明 photo1
        if(StringUtils.isNotNull(car.getPhoto1()) || StringUtils.isNotEmpty(car.getPhoto1())){
            DtFile file = new DtFile();
            file.setFileId(Long.valueOf(car.getPhoto1()));
            List<DtFile> files1 = dtFileService.selectDtFileList(file);
            if(!files1.isEmpty()){
                car.setPhoto1(files1.get(0).getUrl());
            }
        }
        //行驶证照片 drilicenseprint
        if(StringUtils.isNotNull(car.getDrilicenseprint()) || StringUtils.isNotEmpty(car.getDrilicenseprint())){
            DtFile file = new DtFile();
            file.setFileId(Long.valueOf(car.getDrilicenseprint()));
            List<DtFile> files = dtFileService.selectDtFileList(file);
            if(!files.isEmpty()){
                car.setDrilicenseprint(files.get(0).getUrl());
            }
        }

        //车辆照片
        if(StringUtils.isNotNull(car.getPhoto()) || StringUtils.isNotEmpty(car.getPhoto())){
            DtFile file = new DtFile();
            try {
                file.setFileId(Long.valueOf(car.getPhoto()));
                List<DtFile> files = dtFileService.selectDtFileList(file);
                if(!files.isEmpty()){
                    car.setPhotourl(files.get(0).getUrl());
                }
            }catch (Exception e){
                car.setPhotourl(car.getPhoto());
            }

        }
        mmap.put("dtCar", car);
        return prefix + "/carDetail";
    }


    /**
     * 新增保存车辆信息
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
     * 新增保存车辆信息
     */
    @RequiresPermissions("core:car:add")
    @Log(title = "新增保存车辆信息", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@RequestParam("str") String str, MultipartFile photo)
    {
        DtCar dtCar = JSON.parseObject(str,DtCar.class);
        DtSchool dtSchool = new DtSchool();
        dtSchool.setInscode(dtCar.getInscode());
        List<DtSchool> list = dtSchoolService.selectDtSchoolList(dtSchool);
        if(list.size() == 1) {
            if(null!=photo){
                //上传文件
                RestResult<ImageResponse> result = commonService.uploadImage("18", photo);
                if(result.getErrorcode().equals("000000")){
                    dtCar.setPhoto(String.valueOf(result.getData().getId()));
                }else{
                    return AjaxResult.error(result.getMessage());
                }
            }
            dtCar.setPhoto("1");
            dtCar.setSchoolName(list.get(0).getSchoolname());
            dtCar.setCheckStatus(1);
            dtCar.setSyncStatus(2);
            dtCar.setSourceType(1);
            dtCar.setDelstatus(0);
            return toAjax(dtCarService.insertDtCar(dtCar));
        }else{
            return AjaxResult.error("培训机构编号不存在或不唯一");
        }

    }

    /**
     * 修改车辆信息
     */
    @RequiresPermissions("core:car:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Integer id, ModelMap mmap)
    {
        DtSchool dtSchool = new DtSchool();
        List<DtSchool> list = dtSchoolService.selectDtSchoolList(dtSchool);
        mmap.put("schools", list);
        DtCar dtCar = dtCarService.selectDtCarById(id);
        mmap.put("dtCar", dtCar);
        List<DtTraintype> perdritypes = sysDictDataService.selectTraintype("dt_common_traintype") ;
        String[] perdritype = dtCar.getPerdritype().split(",");//准驾车型
        if(perdritypes.size()>0){
            for (DtTraintype type : perdritypes) {
                for (String dri : perdritype) {
                    if(type.getId().equals(dri)){
                        type.setFlag(true);
                        break;
                    }
                }
            }
        }
        mmap.put("perdritypes", perdritypes);
        return prefix + "/edit";
    }

    /**
     * 修改保存车辆信息
     */
    @RequiresPermissions("core:car:edit")
    @Log(title = "修改保存车辆信息", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@RequestParam("str") String str,MultipartFile photo)
    {
        DtCar dtCar = JSON.parseObject(str,DtCar.class);
        if(null!=photo){
            //上传文件
            RestResult<ImageResponse> result = commonService.uploadImage("18", photo);
            if(result.getErrorcode().equals("000000")){
                dtCar.setPhoto(String.valueOf(result.getData().getId()));
            }else{
                return AjaxResult.error(result.getMessage());
            }
        }
        return toAjax(dtCarService.updateDtCar(dtCar));
    }

    /**
     * 删除车辆信息
     */
    @RequiresPermissions("core:car:remove")
    @Log(title = "删除车辆信息", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtCarService.deleteDtCarByIds(ids));
    }

    @RequiresPermissions("core:car:changeSyncStatus")
    @Log(title = "变更车辆备案状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeSyncStatus")
    @ResponseBody
    public AjaxResult changeSyncStatus(String ids,Integer syncStatus,String reason)
    {
        return toAjax(commonService.changeSyncStatus("car",ids,syncStatus,reason));
    }

    @RequiresPermissions("core:car:changeCheckStatus")
    @Log(title = "变更车辆审核状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeCheckStatus")
    @ResponseBody
    public AjaxResult changeCheckStatus(String ids,Integer checkStatus,String reason)
    {
        return toAjax(commonService.changeCheckStatus("car",ids,checkStatus,reason));
    }

    @RequiresPermissions("core:car:changeBlackStatus")
    @Log(title = "变更车辆拉黑状态", businessType = BusinessType.OTHER, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/changeBlackStatus")
    @ResponseBody
    public AjaxResult changeBlackStatus(String ids,Integer blackStatus,String reason)
    {

        /*System.out.println(ids);
        System.out.println(blackStatus);
        System.out.println(reason);*/
        //return toAjax(1);
        return toAjax(commonService.changeBlackStatus("car",ids,blackStatus,reason));
    }

    @RequiresPermissions("core:car:syncStatusView")
    @GetMapping("/syncStatusView")
    public String syncStatusView()
    {
        return prefix + "/syncStatusView";
    }

    @RequiresPermissions("core:car:checkStatusView")
    @GetMapping("/checkStatusView")
    public String checkStatusView()
    {
        return prefix + "/checkStatusView";
    }

    @RequiresPermissions("core:car:blackStatusView")
    @GetMapping("/blackStatusView")
    public String blackStatusView()
    {
        return prefix + "/blackStatusView";
    }

    @RequiresPermissions("core:car:edit")
    @Log(title = "变更车辆培训状态", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/changeBusistatus")
    @ResponseBody
    public AjaxResult changeBusistatus(String ids,Integer busistatus,String reason)
    {
        /*dtCar.setUpdateBy(ShiroUtils.getSysUser().getUserName());
        return toAjax(dtCarService.changeBusistatus(dtCar));*/
        return toAjax(commonService.changeBusistatus("car",ids,busistatus,reason));

    }
}
