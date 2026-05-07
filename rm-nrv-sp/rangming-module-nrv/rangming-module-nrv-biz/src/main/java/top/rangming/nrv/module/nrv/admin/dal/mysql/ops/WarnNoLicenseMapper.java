package top.rangming.nrv.module.nrv.admin.dal.mysql.ops;

import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.bean.base.BaseQueryBean;
import top.rangming.nrv.module.nrv.admin.bean.ops.MonthResultBean;
import top.rangming.nrv.module.nrv.admin.bean.ops.NoLicenseBean;
import top.rangming.nrv.module.nrv.admin.bean.ops.StadBean;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.ops.WarnNoLicense;
import top.rangming.nrv.module.nrv.admin.dto.ops.WarnNoLicenseRankDTO;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
@DS("nrvsp")
public interface WarnNoLicenseMapper extends BaseMapperX<WarnNoLicense> {

}