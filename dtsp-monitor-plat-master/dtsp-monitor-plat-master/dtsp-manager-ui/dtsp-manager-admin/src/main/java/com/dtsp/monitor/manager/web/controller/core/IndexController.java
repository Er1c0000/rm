package com.dtsp.monitor.manager.web.controller.core;

import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.data.system.pub.Vo.CalStudentVo;
import com.dtsp.monitor.data.system.pub.Vo.RealCntVo;
import com.dtsp.monitor.data.system.pub.Vo.RealDataVo;
import com.dtsp.monitor.data.system.pub.service.IDtCarService;
import com.dtsp.monitor.data.system.pub.service.IDtCoachService;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolService;
import com.dtsp.monitor.data.system.pub.service.IDtStudentService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

/**
 * 学员Controller
 *
 * @author sh
 * @date 2024-06-24
 */
@Controller
@RequestMapping("/core/index")
public class IndexController extends BaseController {
    private static final Logger logger = LoggerFactory.getLogger(IndexController.class);
    private String prefix = "core/index";
    @Autowired
    private IDtSchoolService dtSchoolService;
    @Autowired
    private IDtCarService dtCarService;
    @Autowired
    private IDtCoachService dtCoachService;
    @Autowired
    private IDtStudentService dtStudentService;

    @RequiresPermissions("core:index")
    @GetMapping()
    public String index(ModelMap mmap) {
        RealDataVo realDataVo = dtSchoolService.countRealData();
        List<RealCntVo> schoolCnt = dtSchoolService.calSchoolCntByDistrict();
        List<RealCntVo> carCnt = dtCarService.calCarCntByDistrict();
        List<RealCntVo> coachCnt = dtCoachService.calCoachCntByDistrict();
        List<CalStudentVo> calStudentVos = dtStudentService.calStudentByDistrict();
        logger.info("根据区域统计数据：realDataVo={}", JSONObject.toJSONString(realDataVo));
        logger.info("根据区域统计数据：schoolCnt={}", JSONObject.toJSONString(schoolCnt));
        logger.info("根据区域统计数据：carCnt={}", JSONObject.toJSONString(carCnt));
        logger.info("根据区域统计数据：coachCnt={}", JSONObject.toJSONString(coachCnt));
        mmap.put("realData", realDataVo);
        mmap.put("schoolCnt", schoolCnt);
        mmap.put("carCnt", carCnt);
        mmap.put("coachCnt", coachCnt);
        mmap.put("calStudentVos", calStudentVos);
        return prefix + "/index";
    }

    @RequiresPermissions("core:map")
    @GetMapping("/map")
    public String map(ModelMap mmap) {
        return "core/map/map";
    }
}
