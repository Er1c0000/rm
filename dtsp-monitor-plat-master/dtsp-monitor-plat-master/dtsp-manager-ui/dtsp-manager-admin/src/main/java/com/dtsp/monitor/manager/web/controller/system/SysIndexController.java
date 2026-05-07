package com.dtsp.monitor.manager.web.controller.system;

import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.base.common.config.DtspConfig;
import com.dtsp.monitor.base.common.constant.ShiroConstants;
import com.dtsp.monitor.base.common.core.controller.BaseController;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.core.domain.entity.SysMenu;
import com.dtsp.monitor.base.common.core.domain.entity.SysUser;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.base.common.utils.CookieUtils;
import com.dtsp.monitor.base.common.utils.DateUtils;
import com.dtsp.monitor.base.common.utils.ServletUtils;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.data.system.pub.Vo.CalStudentVo;
import com.dtsp.monitor.data.system.pub.Vo.CheckTotalVo;
import com.dtsp.monitor.data.system.pub.Vo.RealCntVo;
import com.dtsp.monitor.data.system.pub.Vo.RealDataVo;
import com.dtsp.monitor.data.system.pub.service.*;
import com.dtsp.monitor.manager.framework.shiro.service.SysPasswordService;
import com.dtsp.monitor.manager.system.service.ISysConfigService;
import com.dtsp.monitor.manager.system.service.ISysMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

/**
 * 首页 业务处理
 * 
 * @author sh
 */
@Controller
public class SysIndexController extends BaseController
{
    @Autowired
    private ISysMenuService menuService;

    @Autowired
    private ISysConfigService configService;

    @Autowired
    private SysPasswordService passwordService;

    @Autowired
    private IDtSchoolService dtSchoolService;
    @Autowired
    private IDtCarService dtCarService;
    @Autowired
    private IDtCoachService dtCoachService;
    @Autowired
    private IDtStudentService dtStudentService;

    @Autowired
    private IDtRegionsService dtRegionsService;

    @Autowired
    private IDtExamineService dtExamineService;

    @Autowired
    private IDtSecurityService dtSecurityService;

    // 系统首页
    @GetMapping("/index")
    public String index(ModelMap mmap)
    {
        // 取身份信息
        SysUser user = getSysUser();
        // 根据用户id取出菜单
        List<SysMenu> menus = menuService.selectMenusByUser(user);
        mmap.put("menus", menus);
        mmap.put("user", user);
        mmap.put("sideTheme", configService.selectConfigByKey("sys.index.sideTheme"));
        mmap.put("skinName", configService.selectConfigByKey("sys.index.skinName"));
        Boolean footer = Convert.toBool(configService.selectConfigByKey("sys.index.footer"), true);
        Boolean tagsView = Convert.toBool(configService.selectConfigByKey("sys.index.tagsView"), true);
        mmap.put("footer", footer);
        mmap.put("tagsView", tagsView);
        mmap.put("mainClass", contentMainClass(footer, tagsView));
        mmap.put("copyrightYear", DtspConfig.getCopyrightYear());
        mmap.put("demoEnabled", DtspConfig.isDemoEnabled());
        mmap.put("isDefaultModifyPwd", initPasswordIsModify(user.getPwdUpdateDate()));
        mmap.put("isPasswordExpired", passwordIsExpiration(user.getPwdUpdateDate()));
        mmap.put("isMobile", ServletUtils.checkAgentIsMobile(ServletUtils.getRequest().getHeader("User-Agent")));

        // 菜单导航显示风格
        String menuStyle = configService.selectConfigByKey("sys.index.menuStyle");
        // 移动端，默认使左侧导航菜单，否则取默认配置
        String indexStyle = ServletUtils.checkAgentIsMobile(ServletUtils.getRequest().getHeader("User-Agent")) ? "index" : menuStyle;

        // 优先Cookie配置导航菜单
        Cookie[] cookies = ServletUtils.getRequest().getCookies();
        for (Cookie cookie : cookies)
        {
            if (StringUtils.isNotEmpty(cookie.getName()) && "nav-style".equalsIgnoreCase(cookie.getName()))
            {
                indexStyle = cookie.getValue();
                break;
            }
        }
        String webIndex = "topnav".equalsIgnoreCase(indexStyle) ? "index-topnav" : "index";
        return webIndex;
    }

    // 锁定屏幕
    @GetMapping("/lockscreen")
    public String lockscreen(ModelMap mmap)
    {
        mmap.put("user", getSysUser());
        ServletUtils.getSession().setAttribute(ShiroConstants.LOCK_SCREEN, true);
        return "lock";
    }

    // 解锁屏幕
    @PostMapping("/unlockscreen")
    @ResponseBody
    public AjaxResult unlockscreen(String password)
    {
        SysUser user = getSysUser();
        if (StringUtils.isNull(user))
        {
            return AjaxResult.error("服务器超时，请重新登录");
        }
        if (passwordService.matches(user, password))
        {
            ServletUtils.getSession().removeAttribute(ShiroConstants.LOCK_SCREEN);
            return AjaxResult.success();
        }
        return AjaxResult.error("密码不正确，请重新输入。");
    }

    // 切换主题
    @GetMapping("/system/switchSkin")
    public String switchSkin()
    {
        return "skin";
    }

    // 切换菜单
    @GetMapping("/system/menuStyle/{style}")
    public void menuStyle(@PathVariable String style, HttpServletResponse response)
    {
        CookieUtils.setCookie(response, "nav-style", style);
    }

    // 系统介绍
    @GetMapping("/system/main")
    public String main(ModelMap mmap)
    {
        mmap.put("version", DtspConfig.getVersion());
        return "main";
    }

    // 系统介绍
    @GetMapping("/system/data")
    public String data(ModelMap mmap) throws ExecutionException, InterruptedException {

        // 使用 CompletableFuture 并发执行查询任务
        CompletableFuture<RealDataVo> realDataFuture = CompletableFuture.supplyAsync(() -> dtSchoolService.countRealData());
        CompletableFuture<List<RealCntVo>> schoolCntFuture = CompletableFuture.supplyAsync(() -> dtSchoolService.calSchoolCntByDistrict());
        CompletableFuture<List<RealCntVo>> carCntFuture = CompletableFuture.supplyAsync(() -> dtCarService.calCarCntByDistrict());
        CompletableFuture<List<RealCntVo>> coachCntFuture = CompletableFuture.supplyAsync(() -> dtCoachService.calCoachCntByDistrict());
        CompletableFuture<List<RealCntVo>> regionCntFuture = CompletableFuture.supplyAsync(() -> dtRegionsService.calRegionCntByDistrict());
        CompletableFuture<List<CalStudentVo>> studentVosFuture = CompletableFuture.supplyAsync(() -> dtStudentService.calStudentByDistrict());

        // 在线车辆统计（可继续异步化）
        CompletableFuture<Long> carOnlineCntFuture = CompletableFuture.supplyAsync(() -> dtCarService.getCarOnlineCnt());
        CompletableFuture<Long> pxCarOnlineCntFuture = CompletableFuture.supplyAsync(() -> dtCarService.getCarPxOnlineCnt());


        //查询审核统计数据
        CompletableFuture<CheckTotalVo> checkSchoolCnt = CompletableFuture.supplyAsync(() -> dtSchoolService.checkTotalByDistrict());
        CompletableFuture<CheckTotalVo> checkRegionsCnt = CompletableFuture.supplyAsync(() -> dtRegionsService.checkTotalByDistrict());
        CompletableFuture<CheckTotalVo> checkCoachCnt = CompletableFuture.supplyAsync(() -> dtCoachService.checkTotalByDistrict());
        CompletableFuture<CheckTotalVo> checkExamineCnt = CompletableFuture.supplyAsync(() -> dtExamineService.checkTotalByDistrict());
        CompletableFuture<CheckTotalVo> checkSecurityCnt = CompletableFuture.supplyAsync(() -> dtSecurityService.checkTotalByDistrict());
        CompletableFuture<CheckTotalVo> checkCarCnt = CompletableFuture.supplyAsync(() -> dtCarService.checkTotalByDistrict());


        // 等待所有任务完成
        CompletableFuture.allOf(realDataFuture, schoolCntFuture, carCntFuture,
                coachCntFuture, regionCntFuture, studentVosFuture,
                carOnlineCntFuture, pxCarOnlineCntFuture,
                checkSchoolCnt, checkRegionsCnt, checkCoachCnt, checkExamineCnt, checkSecurityCnt, checkCarCnt).join();

        // 获取结果
        RealDataVo realDataVo = realDataFuture.get();
        List<RealCntVo> schoolCnt = schoolCntFuture.get();
        List<RealCntVo> carCnt = carCntFuture.get();
        List<RealCntVo> coachCnt = coachCntFuture.get();
        List<RealCntVo> regionCnt = regionCntFuture.get();
        List<CalStudentVo> calStudentVos = studentVosFuture.get();

        // 日志记录
        logger.info("根据区域统计数据：realDataVo={}", JSONObject.toJSONString(realDataVo));
        logger.info("根据区域统计数据：schoolCnt={}", JSONObject.toJSONString(schoolCnt));
        logger.info("根据区域统计数据：carCnt={}", JSONObject.toJSONString(carCnt));
        logger.info("根据区域统计数据：coachCnt={}", JSONObject.toJSONString(coachCnt));
        logger.info("根据区域统计数据：regionCnt={}", JSONObject.toJSONString(regionCnt));

        // 存入模型
        mmap.put("realData", realDataVo);
        mmap.put("schoolCnt", schoolCnt);
        mmap.put("carCnt", carCnt);
        mmap.put("coachCnt", coachCnt);
        mmap.put("regionCnt", regionCnt);
        mmap.put("calStudentVos", calStudentVos);

        // 在线车辆统计（可继续异步化）
        Long carOnlineCnt = carOnlineCntFuture.get();
        Long pxCarOnlineCnt = pxCarOnlineCntFuture.get();
        mmap.put("carOnlineCnt", carOnlineCnt);
        mmap.put("pxCarOnlineCnt", pxCarOnlineCnt);

        // 汇总学生信息
        CalStudentVo total = new CalStudentVo();
        calStudentVos.forEach(d -> {
            total.setCnt(total.getCnt() + d.getCnt());
            total.setGraCnt(total.getGraCnt() + d.getGraCnt());
            total.setSub1Cnt(total.getSub1Cnt() + d.getSub1Cnt());
            total.setSub23Cnt(total.getSub23Cnt() + d.getSub23Cnt());
            total.setSub4Cnt(total.getSub4Cnt() + d.getSub4Cnt());
        });
        mmap.put("calStudentVosTotal", total);

        CheckTotalVo checkTotal = new CheckTotalVo();
        checkTotal.setCarCheck(checkCarCnt.get().getCarCheck());
        checkTotal.setCarUnCheck(checkCarCnt.get().getCarUnCheck());
        checkTotal.setCoachCheck(checkCoachCnt.get().getCoachCheck());
        checkTotal.setCoachUnCheck(checkCoachCnt.get().getCoachUnCheck());
        checkTotal.setExamineCheck(checkExamineCnt.get().getExamineCheck());
        checkTotal.setExamineUnCheck(checkExamineCnt.get().getExamineUnCheck());
        checkTotal.setRegionsCheck(checkRegionsCnt.get().getRegionsCheck());
        checkTotal.setRegionsUnCheck(checkRegionsCnt.get().getRegionsUnCheck());
        checkTotal.setSecurityCheck(checkSecurityCnt.get().getSecurityCheck());
        checkTotal.setSecurityUnCheck(checkSecurityCnt.get().getSecurityUnCheck());
        checkTotal.setSchoolCheck(checkSchoolCnt.get().getSchoolCheck());
        checkTotal.setSchoolUnCheck(checkSchoolCnt.get().getSchoolUnCheck());
        mmap.put("checkTotal", checkTotal);
        logger.info("根据区域统计数据：checkTotal={}", JSONObject.toJSONString(checkTotal));

        return "main";
    }

    // content-main class
    public String contentMainClass(Boolean footer, Boolean tagsView)
    {
        if (!footer && !tagsView)
        {
            return "tagsview-footer-hide";
        }
        else if (!footer)
        {
            return "footer-hide";
        }
        else if (!tagsView)
        {
            return "tagsview-hide";
        }
        return StringUtils.EMPTY;
    }

    // 检查初始密码是否提醒修改
    public boolean initPasswordIsModify(Date pwdUpdateDate)
    {
        Integer initPasswordModify = Convert.toInt(configService.selectConfigByKey("sys.account.initPasswordModify"));
        return initPasswordModify != null && initPasswordModify == 1 && pwdUpdateDate == null;
    }

    // 检查密码是否过期
    public boolean passwordIsExpiration(Date pwdUpdateDate)
    {
        Integer passwordValidateDays = Convert.toInt(configService.selectConfigByKey("sys.account.passwordValidateDays"));
        if (passwordValidateDays != null && passwordValidateDays > 0)
        {
            if (StringUtils.isNull(pwdUpdateDate))
            {
                // 如果从未修改过初始密码，直接提醒过期
                return true;
            }
            Date nowDate = DateUtils.getNowDate();
            return DateUtils.differentDaysByMillisecond(nowDate, pwdUpdateDate) > passwordValidateDays;
        }
        return false;
    }
}
