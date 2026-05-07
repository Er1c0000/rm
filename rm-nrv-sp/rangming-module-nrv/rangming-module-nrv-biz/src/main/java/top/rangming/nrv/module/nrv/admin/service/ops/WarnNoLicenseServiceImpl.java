package top.rangming.nrv.module.nrv.admin.service.ops;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.module.nrv.admin.bean.base.BaseQueryBean;
import top.rangming.nrv.module.nrv.admin.bean.base.QueryBean;
import top.rangming.nrv.module.nrv.admin.bean.ops.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.ops.WarnNoLicense;
import top.rangming.nrv.module.nrv.admin.dal.mysql.ops.BaseInfoDriverMapper;
import top.rangming.nrv.module.nrv.admin.dal.mysql.ops.BaseInfoVehicleMapper;
import top.rangming.nrv.module.nrv.admin.dal.mysql.ops.WarnNoLicenseMapper;
import top.rangming.nrv.module.nrv.admin.dto.ops.WarnNoLicenseRankDTO;
import top.rangming.nrv.module.nrv.admin.enums.ops.DataLevelType;
import top.rangming.nrv.module.nrv.admin.enums.ops.MergeAreaType;
import top.rangming.nrv.module.nrv.admin.enums.ops.WarnNoLicense_TypeEnum;
import top.rangming.nrv.module.nrv.admin.util.ops.ConvertUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.*;

@Service
@DS("nrvsp")
public class WarnNoLicenseServiceImpl extends ServiceImpl<WarnNoLicenseMapper, WarnNoLicense> implements IWarnNoLicenseService {
}