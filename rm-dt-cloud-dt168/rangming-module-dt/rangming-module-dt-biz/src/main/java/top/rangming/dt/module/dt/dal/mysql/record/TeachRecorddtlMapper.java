package top.rangming.dt.module.dt.dal.mysql.record;



import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.dt.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.dt.module.dt.controller.admin.record.vo.RecordPagSelectVO;
import top.rangming.dt.module.dt.controller.admin.record.vo.RecordPageReqVO;
import top.rangming.dt.module.dt.dal.dataobject.record.TeachRecorddtlDO;
import top.rangming.dt.module.dt.dal.dataobject.teachsubject.TeachSubjectDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


@Mapper
public interface TeachRecorddtlMapper extends BaseMapperX<TeachRecorddtlDO> {

    List<TeachRecorddtlDO> selectDtTeachRecorddtlList(TeachRecorddtlDO teachRecorddtlReq);

    default PageResult<TeachRecorddtlDO> selectPage(RecordPagSelectVO reqVO) {
        LambdaQueryWrapperX<TeachRecorddtlDO> queryWrapper = new LambdaQueryWrapperX<TeachRecorddtlDO>()
                .betweenIfPresent(TeachRecorddtlDO::getStarttime, reqVO.getReqstarttime(), reqVO.getReqendtime())
                .betweenIfPresent(TeachRecorddtlDO::getEndtime, reqVO.getReqstarttime(), reqVO.getReqendtime())
                .eqIfPresent(TeachRecorddtlDO::getSubjectid, reqVO.getSubjectid())
                .eqIfPresent(TeachRecorddtlDO::getInscode, reqVO.getInscode())
                //.inIfPresent(TeachRecorddtlDO::getStunum, reqVO.getStunumList())
                .likeIfPresent(TeachRecorddtlDO::getStudentName, reqVO.getStudentName())
                .likeIfPresent(TeachRecorddtlDO::getCoachName, reqVO.getCoachName())
                .eqIfPresent(TeachRecorddtlDO::getLicnum, reqVO.getLicnum())
                .eqIfPresent(TeachRecorddtlDO::getTraintype, reqVO.getTraintype())
                .eqIfPresent(TeachRecorddtlDO::getCheckState, reqVO.getCheckState())
                .orderByDesc(TeachRecorddtlDO::getId); // 根据实际需求排序字段调整
        return selectPage(reqVO, queryWrapper);






    }




}
