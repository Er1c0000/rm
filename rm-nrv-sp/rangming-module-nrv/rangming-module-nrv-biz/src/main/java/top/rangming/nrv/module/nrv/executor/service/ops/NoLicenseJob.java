//package top.rangming.nrv.module.nrv.executor.service.ops;
//
//import cn.hutool.core.collection.CollUtil;
//import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;
//import top.rangming.nrv.module.nrv.admin.bean.base.QueryBean;
//import top.rangming.nrv.module.nrv.admin.dal.dataobject.ops.WarnNoLicense;
//import top.rangming.nrv.module.nrv.admin.dal.dataobject.ops.WarningParameter;
//import top.rangming.nrv.module.nrv.admin.enums.ops.WarnNoLicense_TypeEnum;
////import top.rangming.nrv.module.nrv.admin.service.old.adl.AdlPersonService;
////import top.rangming.nrv.module.nrv.admin.service.old.adl.AdlVehicleService;
//import top.rangming.nrv.module.nrv.admin.service.adl.driver.AdlDriverService;
//import top.rangming.nrv.module.nrv.admin.service.adl.vehicle.AdlVehicleService;
//import top.rangming.nrv.module.nrv.admin.service.operate.OperateDepartService;
//import top.rangming.nrv.module.nrv.admin.service.ops.IWarnNoLicenseService;
//import top.rangming.nrv.module.nrv.admin.service.ops.IWarningParameterService;
//import top.rangming.nrv.module.nrv.executor.config.GlobalConfig;
//import top.rangming.nrv.module.nrv.executor.utils.ops.DateUtils;
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import lombok.extern.slf4j.Slf4j;
//import org.quartz.Job;
//import org.quartz.JobDataMap;
//import org.quartz.JobExecutionContext;
//import org.quartz.JobExecutionException;
//import org.springframework.transaction.annotation.Transactional;
//
//import javax.annotation.Resource;
//import java.util.*;
//import java.util.stream.Collectors;
//
//@Slf4j
//public class NoLicenseJob implements Job {
//
//   @Resource
//   private OperateDepartService operateDepartService;
//
//   @Resource
//   private IWarnNoLicenseService warnNoLicenseService;
//
//   @Resource
//   private AdlVehicleService adlVehicleService;
//
//   @Resource
//   private AdlDriverService adlDriverService;
//
//   @Resource
//   private IWarningParameterService warningParameterService;
//
//   @Resource
//   private GlobalConfig globalConfig;
//
//   @Override
//   @Transactional
//   @TenantIgnore
//   public void execute(JobExecutionContext context) throws JobExecutionException {
//      log.info("NoLicenseJob(无证营运) run 【start】");
//
//      try {
//         List<WarnNoLicense> noLicenses = new ArrayList<>();
//
//         // 查询违规运营数据
//         QueryBean queryBean = getQueryBean(context);
//         List<Map<String, Object>> operateDeparts = operateDepartService.selectNoLicenseList(queryBean);
//
//         // 获取当前合法的车辆和驾驶证信息
//         Set<String> vehicleNos = adlVehicleService.getVehicleNoListByStatus(1);
//         Set<String> licenseIds = adlDriverService.getLicenseNoListByStatus(1);
//
//         if (!CollUtil.isEmpty(operateDeparts)) {
//            for (Map<String, Object> operateDepart : operateDeparts) {
//
//               // 检查车辆
//               String vehicleNo = (String) operateDepart.get("vehicleNo");
//               if (!vehicleNos.contains(vehicleNo)) {
//                  WarnNoLicense record = getRecord(operateDepart, WarnNoLicense_TypeEnum.VEHICLE.getValue());
//                  noLicenses.add(record);
//               }
//
//               // 检查驾驶证
//               String licenseId = (String) operateDepart.get("licenseId");
//               if (licenseId != null && !licenseIds.contains(licenseId.toUpperCase())) {
//                  WarnNoLicense record = getRecord(operateDepart, WarnNoLicense_TypeEnum.PERSON.getValue());
//                  noLicenses.add(record);
//               }
//            }
//         }
//
//         // 批量保存预警记录
//         if (!CollUtil.isEmpty(noLicenses)) {
//            List<String> orderIds = noLicenses.stream().map(WarnNoLicense::getOrderId).collect(Collectors.toList());
//            // 先删除旧数据
//            warnNoLicenseService.remove(
//                    new QueryWrapper<WarnNoLicense>().in("order_id", orderIds)
//            );
//
//            // 批量插入新数据
//            warnNoLicenseService.saveBatch(noLicenses);
//         }
//
//         log.info("NoLicenseJob(无证营运) run 【success】");
//
//      } catch (Exception e) {
//         log.error("NoLicenseJob(无证营运) run 【exception】: {}", e.getMessage(), e);
//
//      }
//   }
//
//   /**
//    * 构造查询参数
//    */
//   @TenantIgnore
//   private QueryBean getQueryBean(JobExecutionContext context) {
//      JobDataMap jobDataMap = context.getJobDetail().getJobDataMap();
//      Long paramId = (Long) jobDataMap.get("paramId");
//
//      WarningParameter warningParameter = warningParameterService.getById(paramId);
//
//      String dateString = DateUtils.getDateString(new Date(), "yyyyMMdd");
//      String start = dateString + warningParameter.getStartTime().replace(":", "").trim();
//      String end = DateUtils.getDateString(new Date(), "yyyyMMddHHmmss");
//
//      // 提前 N 分钟
//      Integer offsetMinute = globalConfig.getNoLicenseJobTime();
//      String oneBefore = DateUtils.getDateString(DateUtils.addMinute(new Date(), -offsetMinute), "yyyyMMddHHmmss");
//
//      QueryBean queryBean = new QueryBean();
//      queryBean.setEndTime(Long.valueOf(end));
//
//      if (Long.parseLong(oneBefore) < Long.parseLong(start)) {
//         queryBean.setStartTime(Long.valueOf(start));
//      } else {
//         queryBean.setStartTime(Long.valueOf(oneBefore));
//      }
//
//      queryBean.setAddress(null);
//      return queryBean;
//   }
//
//   /**
//    * 构造无证营运记录
//    */
//   private WarnNoLicense getRecord(Map<String, Object> operateDepart, int type) {
//      WarnNoLicense warnNoLicense = new WarnNoLicense();
//      warnNoLicense.setType(type);
//      warnNoLicense.setWarnTime((Long) operateDepart.get("depTime"));
//      warnNoLicense.setCompanyId((String) operateDepart.get("companyId"));
//      warnNoLicense.setOrderId((String) operateDepart.get("orderId"));
//      warnNoLicense.setReserved((String) operateDepart.get("driverPhone"));
//      warnNoLicense.setVehicleNo((String) operateDepart.get("vehicleNo"));
//      warnNoLicense.setLicenseId((String) operateDepart.get("licenseId"));
//      warnNoLicense.setReserved2((Integer) operateDepart.get("address"));
//      warnNoLicense.setReserved3((String) operateDepart.get("driverName"));
//      warnNoLicense.setCreateTime(new Date());
//      return warnNoLicense;
//   }
//}