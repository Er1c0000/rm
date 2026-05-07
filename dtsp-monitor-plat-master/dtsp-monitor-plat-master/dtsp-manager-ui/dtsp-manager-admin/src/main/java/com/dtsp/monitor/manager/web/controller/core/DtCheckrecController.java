package com.dtsp.monitor.manager.web.controller.core;

import java.security.SecureRandom;
import java.util.List;
import java.util.Objects;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.dtsp.monitor.base.common.enums.LogLevel;
import com.dtsp.monitor.base.common.utils.DateUtils;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.data.system.pub.Vo.ImageResponse;
import com.dtsp.monitor.data.system.pub.Vo.RestResult;
import com.dtsp.monitor.data.system.pub.service.ICommonService;
import com.dtsp.monitor.data.system.pub.service.IDtJurisdictionService;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.dtsp.monitor.base.common.annotation.Log;
import com.dtsp.monitor.base.common.enums.BusinessType;
import com.dtsp.monitor.data.system.pub.domain.DtCheckrec;
import com.dtsp.monitor.data.system.pub.service.IDtCheckrecService;
import org.springframework.stereotype.Controller;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.poi.ExcelUtil;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 业务申请流水Controller
 * 
 * @author sh
 * @date 2024-09-18
 */
@Controller
@RequestMapping("/core/checkrec")
public class DtCheckrecController extends BaseController
{
    private String prefix = "core/checkrec";

    @Autowired
    private IDtCheckrecService dtCheckrecService;
    @Autowired
    private ICommonService commonService;
    @Autowired
    private IDtJurisdictionService dtJurisdictionService;
    @Autowired
    private IDtSchoolService dtSchoolService;

    @RequiresPermissions("core:checkrec:view")
    @GetMapping()
    public String checkrec()
    {
        return prefix + "/checkrec";
    }

    /**
     * 查询业务申请流水列表
     */
    @RequiresPermissions("core:checkrec:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DtCheckrec dtCheckrec)
    {
        if(Objects.nonNull(dtCheckrec.getJurid())){
            List<Long> jurids = dtJurisdictionService.selectChiledcodeList(dtCheckrec.getJurid());
            dtCheckrec.setJurids(jurids);
        }else{
            if(!ShiroUtils.getSysUser().isAdmin()){
                List<Long> jurids = dtJurisdictionService.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
                dtCheckrec.setJurids(jurids);
            }
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> schoolids = dtSchoolService.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
            dtCheckrec.setSchoolids(schoolids);
        }
        startPage();
        List<DtCheckrec> list = dtCheckrecService.selectDtCheckrecList(dtCheckrec);
        return getDataTable(list);
    }

    /**
     * 导出业务申请流水列表
     */
    @RequiresPermissions("core:checkrec:export")
    @Log(title = "业务申请流水", businessType = BusinessType.EXPORT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(DtCheckrec dtCheckrec)
    {
        List<DtCheckrec> list = dtCheckrecService.selectDtCheckrecList(dtCheckrec);
        ExcelUtil<DtCheckrec> util = new ExcelUtil<DtCheckrec>(DtCheckrec.class);
        return util.exportExcel(list, "业务申请流水数据");
    }

    /**
     * 新增业务申请流水
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存业务申请流水
     */
    @RequiresPermissions("core:checkrec:add")
    @Log(title = "新增业务申请流水", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DtCheckrec dtCheckrec)
    {
        return toAjax(dtCheckrecService.insertDtCheckrec(dtCheckrec));
    }

    /**
     * 修改业务申请流水
     */
    @RequiresPermissions("core:checkrec:edit")
    @GetMapping("/edit/{applyId}")
    public String edit(@PathVariable("applyId") Long applyId, ModelMap mmap)
    {
        DtCheckrec dtCheckrec = dtCheckrecService.selectDtCheckrecByApplyId(applyId);
        if(dtCheckrec.getTranstype()==5L){
            if(dtCheckrec.getMemo1().equals("1")){//1-本地转校 3-异地转入
                dtCheckrec.setMemo1View("本地转校");
            }
            if(dtCheckrec.getMemo1().equals("3")){//1-本地转校 3-异地转入
                dtCheckrec.setMemo1View("异地转入");
            }
        }
        mmap.put("dtCheckrec", dtCheckrec);
        return prefix + "/edit";
    }

    /**
     * 修改保存业务申请流水
     */
    @RequiresPermissions("core:checkrec:edit")
    @Log(title = "修改业务申请流水", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DtCheckrec dtCheckrec)
    {
        return toAjax(dtCheckrecService.updateDtCheckrec(dtCheckrec));
    }

    /**
     * 删除业务申请流水
     */
    @RequiresPermissions("core:checkrec:remove")
    @Log(title = "删除业务申请流水", businessType = BusinessType.DELETE, logLevel = LogLevel.BUSINESS)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dtCheckrecService.deleteDtCheckrecByApplyIds(ids));
    }

    /**
     *
     * @author xsj
     * @date 2023/06/16 11:25
     * @param file 图片文件
     * @param file2 图片文件2
     * @param applyid 报名号
     * @param applyDesc 申请原因描述
     * @param transtype 业务交易类型1-手工划拨 2-手工结算 3-非托管申请 4-退学申请 5-转学 6-结业 7-变更车型
     * @param memo1 转学类型 1-转学（本地） 2-异地转入
     * @param memo2 变更车型 C1、C2
     */
    @Log(title = "新增业务申请流水", businessType = BusinessType.INSERT, logLevel = LogLevel.BUSINESS)
    @PostMapping("/addfile")
    @ResponseBody
    public AjaxResult addfileSave(MultipartFile file, MultipartFile file2, String applyid, String applyDesc, Long transtype, String memo1, String memo2, String memo3)
    {
        /*System.out.println("文件："+file);
        System.out.println("文件："+enrollId);
        System.out.println("文件："+applyDesc);
        System.out.println("文件："+transtype);
        return AjaxResult.success();*/
        DtCheckrec checkrec = dtCheckrecService.selectShCheckrecByBusiId(applyid);//查询该笔流水是否有等待审核的记录
        if(null!=checkrec){
            return  AjaxResult.error("该记录正在等待审核，请勿重复申请！");
        }
        DtCheckrec shCheckrec = new DtCheckrec();
        shCheckrec.setEnrollId(applyid);
        shCheckrec.setBusiId(applyid);
        shCheckrec.setStatus(1L);
        shCheckrec.setApplyUserId(ShiroUtils.getUserId());
        shCheckrec.setApplyUserName(ShiroUtils.getSysUser().getUserName());
        shCheckrec.setTranstype(transtype);//1-手工划拨 2-手工结算 3-非托管申请 4-退学申请 5-转学 6-超期学员 7-变更车型
        shCheckrec.setApplyDesc(applyDesc);
        if(null!=file){
            String type = "";//文件路径
            if(transtype == 4){
                type = "30";
            }
            if(transtype == 5){
                type = "29";
            }
            //上传文件
            RestResult<ImageResponse> result = commonService.uploadImage(type, file);
            if(result.getErrorcode().equals("000000")){
                shCheckrec.setPic(String.valueOf(result.getData().getId()));
            }else{
                return AjaxResult.error(result.getMessage());
            }
        }
        if(null!=file2){
            String type = "";//文件路径
            if(transtype == 4){
                type = "30";
            }
            if(transtype == 5){
                type = "29";
            }
            //上传文件
            RestResult<ImageResponse> result = commonService.uploadImage(type, file);
            if(result.getErrorcode().equals("000000")){
                shCheckrec.setPic2(String.valueOf(result.getData().getId()));
            }else{
                return AjaxResult.error(result.getMessage());
            }
        }
        //shCheckrec.setPic("101720097035670");
        //shCheckrec.setPic2("101720097035670");
        shCheckrec.setMemo1(memo1);
        shCheckrec.setMemo2(memo2);
        //shCheckrec.setMemo3(memo3);
        shCheckrec.setChecktype("1");
        return dtCheckrecService.addfileSave(shCheckrec);
    }

    @RequiresPermissions("core:checkrec:edit")
    @Log(title = "业务申请流水审核", businessType = BusinessType.UPDATE, logLevel = LogLevel.BUSINESS)
    @PostMapping("/checkedit")
    @ResponseBody
    public AjaxResult checkedit(DtCheckrec dtCheckrec)
    {
        dtCheckrec.setChkUserId(ShiroUtils.getUserId());
        dtCheckrec.setChkUserName(ShiroUtils.getSysUser().getUserName());
        return dtCheckrecService.checkedit(dtCheckrec);
    }
}
