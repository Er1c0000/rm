package com.dtsp.monitor.manager.web.controller.demo.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.data.system.pub.domain.DtCar;
import com.dtsp.monitor.data.system.pub.domain.DtJurisdiction;
import com.dtsp.monitor.data.system.pub.domain.DtJurisdictionRegion;
import com.dtsp.monitor.data.system.pub.domain.DtRegions;
import com.dtsp.monitor.data.system.pub.service.IDtCarService;
import com.dtsp.monitor.data.system.pub.service.IDtJurisdictionRegionService;
import com.dtsp.monitor.data.system.pub.service.IDtJurisdictionService;
import com.dtsp.monitor.data.system.pub.service.IDtRegionsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 图标相关
 * 
 * @author sh
 */
@Controller
@RequestMapping("/demo/map")
public class DemoMapController
{
    private String prefix = "demo/map";

    @Autowired
    private IDtRegionsService regionsService;
    @Autowired
    private IDtCarService dtCarService;

    @Autowired
    private IDtJurisdictionService jurisdictionService;
    @Autowired
    private IDtJurisdictionRegionService dtJurisdictionRegionService;

    /**
     * FontAwesome图标
     */
    @GetMapping("/map")
    public String fontAwesome()
    {
        return prefix + "/map";
    }

    @PostMapping("/getMapList")
    @ResponseBody
    public AjaxResult getMapList()
    {

        List<DtRegions> regionsList = this.regionsService.list(new LambdaQueryWrapper<DtRegions>().eq(DtRegions::getDelstatus, 0));

        return AjaxResult.success(regionsList);
    }

    @PostMapping("/getRegMapList")
    @ResponseBody
    public AjaxResult getRegMapList()
    {
        List<DtJurisdiction> jurisdictionList = this.jurisdictionService.list(new LambdaQueryWrapper<DtJurisdiction>().isNotNull(DtJurisdiction::getFjurid));
        Map<Long, String> map = jurisdictionList.stream().collect(
                (HashMap<Long, String>::new),
                (m, v) -> m.put(v.getJurid(), v.getJurname()),
                HashMap::putAll);

        List<DtJurisdictionRegion> regionsList = this.dtJurisdictionRegionService.list(new LambdaQueryWrapper<DtJurisdictionRegion>().eq(DtJurisdictionRegion::getDelstatus, 0));
        regionsList.forEach(d->{
            d.setJurname(map.get(d.getJuridId()));
        });

        return AjaxResult.success(regionsList);
    }

    @PostMapping("/getCarList")
    @ResponseBody
    public AjaxResult getCarList()
    {
        List<DtCar> carList = this.dtCarService.getCarOnlineList();

        return AjaxResult.success(carList);
    }

    @PostMapping("/getCarNotOnlineList")
    @ResponseBody
    public AjaxResult getCarNotOnlineList()
    {
        List<DtCar> carList = this.dtCarService.getCarNotOnlineList();

        return AjaxResult.success(carList);
    }

    @PostMapping("/searchVehicle")
    @ResponseBody
    public AjaxResult searchVehicle(@RequestParam String licnum)
    {
        DtCar dtCar = this.dtCarService.selectByLicnum(licnum);

        return AjaxResult.success(dtCar);
    }


}
