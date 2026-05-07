package top.rangming.nrv.module.nrv.admin.dal.mysql.contrast;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.CompanyCompareUsccPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.CompanyCompareUsccSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.CompanyCompareUsccDO;

/**
 * 公司信息有无统计 Mapper
 *
 * @author 让明开发
 */
@DS("nrvgs")
@Mapper
public interface CompanyCompareUsccMapper extends BaseMapperX<CompanyCompareUsccDO> {

    default PageResult<CompanyCompareUsccDO> selectPage(CompanyCompareUsccPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CompanyCompareUsccDO>()
                .eqIfPresent(CompanyCompareUsccDO::getCompanyId, reqVO.getCompanyId())
                .likeIfPresent(CompanyCompareUsccDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(CompanyCompareUsccDO::getResultCode, reqVO.getResultCode())
                .eqIfPresent(CompanyCompareUsccDO::getUscc, reqVO.getUscc())
                .betweenIfPresent(CompanyCompareUsccDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CompanyCompareUsccDO::getUpdateTime));
    }

    // 根据companyId查询记录是否存在rm_gs_nrv171
    @Select("SELECT * FROM rm_gs_nrv171.nrv_company_compare_uscc WHERE company_id = #{companyId} LIMIT 1")
    CompanyCompareUsccDO selectByCompanyId(String companyId);

    // 插入新纪录
    @Insert("INSERT INTO rm_gs_nrv171.nrv_company_compare_uscc "
            + "(company_id, company_name, uscc, result_code) "
            + "VALUES (#{companyId}, #{companyName}, #{uscc}, #{resultCode})")
    int insertDo(CompanyCompareUsccSaveReqVO bean);

    // 根据companyId更新记录
    @Select("UPDATE rm_gs_nrv171.nrv_company_compare_uscc SET "
            + "company_name = #{companyName}, "
            + "uscc = #{uscc}, "
            + "result_code = #{resultCode} "
            + "WHERE company_id = #{companyId}")
    int updateByCompanyId(CompanyCompareUsccSaveReqVO bean);

}