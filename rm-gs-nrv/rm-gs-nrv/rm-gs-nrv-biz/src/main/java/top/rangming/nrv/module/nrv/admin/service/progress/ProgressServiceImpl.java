package top.rangming.nrv.module.nrv.admin.service.progress;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;

import org.springframework.web.bind.annotation.RequestParam;
import top.rangming.nrv.framework.common.exception.ErrorCode;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;
import top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo.OperateDepartVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo.OperatePayRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.progress.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.company.CompanyInfoDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.operate.OperateArriveDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.operate.OperateDepartDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.operate.OperatePayDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.order.OrderCancelDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.order.OrderCreateDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.order.OrderMatchDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.progress.ProgressDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.operate.OperatePayMapper;
import top.rangming.nrv.module.nrv.admin.dal.mysql.order.OrderMapper;
import top.rangming.nrv.module.nrv.admin.dal.mysql.progress.ProgressMapper;
import top.rangming.nrv.module.nrv.admin.service.info.CompanyInfoService;
import top.rangming.nrv.module.nrv.admin.service.operate.OperateDepartService;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * 订单过程 Service 实现类
 *
 * @author 让明开发
 */
@Service
@Validated
public class ProgressServiceImpl implements ProgressService {

    @Resource
    private ProgressMapper progressMapper;
    @Resource
    private OrderMapper orderMapper;
    @Resource
    private OperatePayMapper operatePayMapper;
    @Resource
    private CompanyInfoService companyInfoService;
    @Resource
    private OperateDepartService operateDepartService;

    @Override
    public String createProgress(ProgressSaveReqVO createReqVO) {
        // 插入
        ProgressDO progress = BeanUtils.toBean(createReqVO, ProgressDO.class);
        progressMapper.insert(progress);
        // 返回
        return progress.getOrderId();
    }

    @Override
    public void updateProgress(ProgressSaveReqVO updateReqVO) {
        // 校验存在
        validateProgressExists(updateReqVO.getOrderId());
        // 更新
        ProgressDO updateObj = BeanUtils.toBean(updateReqVO, ProgressDO.class);
        progressMapper.updateById(updateObj);
    }

    @Override
    public void deleteProgress(String id) {
        // 校验存在
        validateProgressExists(id);
        // 删除
        progressMapper.deleteById(id);
    }

    private void validateProgressExists(String id) {
        if (progressMapper.selectById(id) == null) {
            ErrorCode PROGRESS_NOT_EXISTS = new ErrorCode(1000, "订单过程不存在");
            throw exception(PROGRESS_NOT_EXISTS);
        }
    }

    @Override
    @TenantIgnore
    public Map<String, Object> getProgress(@RequestParam("orderId") String orderId) {

        Map<String, Object> resultMap = new HashMap<>();

        ProgressDO progressDO = progressMapper.getByOrderId(orderId);
        if (progressDO == null) {
            resultMap.put("progress", null);
            return resultMap;
        }

        String companyId = progressDO.getCompanyId(); // 假设 ProgressDO 中有 getCompanyId() 方法
        CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(companyId);
        if (companyInfo != null) {
            progressDO.setCompanyName(companyInfo.getCompanyName()); // 假设 ProgressDO 中有 setCompanyName() 方法
            progressDO.setCompanyNameAlias(companyInfo.getCompanyNameAlias()); // 假设 ProgressDO 中有 setCompanyNameAlias() 方法
        }
        resultMap.put("progress", progressDO);

        // 获取
        OperatePayDO operatePayDO = operatePayMapper.selectOne("order_id", orderId);
        if (operatePayDO == null) {
            // 处理 operatePayDO 为空的情况
            resultMap.put("operatePay", null);
            resultMap.put("operateArrive", null);
            return resultMap;
        }

        OperatePayRespVO operatePayRespVO = BeanUtils.toBean(operatePayDO, OperatePayRespVO.class);
        companyId = operatePayDO.getCompanyId();
        companyInfo = companyInfoService.getCompanyInfo(companyId);
        if (companyInfo != null) {
            operatePayRespVO.setCompanyName(companyInfo.getCompanyName());
            operatePayRespVO.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
        } else {
            // 可以设置默认值或保持为空
            operatePayRespVO.setCompanyName(null);
            operatePayRespVO.setCompanyNameAlias(null);
        }

        operatePayRespVO.setCompanyName(companyInfo.getCompanyName());
        operatePayRespVO.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
        resultMap.put("operatePay", operatePayRespVO);

        OperateArriveDO operateArriveDO = operatePayMapper.selectArriveByOrderId(orderId);
        if (operateArriveDO != null) {
            operateArriveDO.setCompanyName(companyInfo.getCompanyName());
            operateArriveDO.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
        }
        resultMap.put("operateArrive", operateArriveDO);

        OperateDepartDO operateDepartDO = operateDepartService.selectDepartByOrderId(orderId);
        if (operateDepartDO != null) {
            OperateDepartVO operateDepartVO = BeanUtils.toBean(operateDepartDO, OperateDepartVO.class);
            operateDepartVO.setCompanyName(companyInfo.getCompanyName());
            operateDepartVO.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
            resultMap.put("operateDepart", operateDepartVO);
        } else
            resultMap.put("operateDepart", null);

        OrderCancelDO orderCancelDO = orderMapper.selectCancelByOrderId(orderId);
        if (orderCancelDO != null) {
            orderCancelDO.setCompanyName(companyInfo.getCompanyName());
            orderCancelDO.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
            resultMap.put("orderCancel", orderCancelDO);
        } else
            resultMap.put("orderCancel", null);

        OrderCreateDO orderCreateDO = orderMapper.selectCreateByOrderId(orderId);
        if (orderCreateDO != null) {
            orderCreateDO.setCompanyName(companyInfo.getCompanyName());
            orderCreateDO.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
            resultMap.put("orderCreate", orderCreateDO);
        } else
            resultMap.put("orderCreate", null);

        OrderMatchDO orderMatchDO = orderMapper.selectMatchByOrderId(orderId);
        if (orderMatchDO != null) {
            orderMatchDO.setCompanyName(companyInfo.getCompanyName());
            orderMatchDO.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
            resultMap.put("orderMatch", orderMatchDO);
        } else
            resultMap.put("orderMatch", null);

        return resultMap;
    }


        @Override
        public PageResult<ProgressDO> getProgressPage(ProgressPageReqVO pageReqVO) {
            // 创建分页对象
            IPage<ProgressDO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());

            // 调用分页查询
            IPage<ProgressDO> result = progressMapper.selectPage(page, pageReqVO);

            // 转换为 PageResult
            return new PageResult<>(result.getRecords(), result.getTotal());
        }

}