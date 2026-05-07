package top.rangming.dt.dt174.dal.mysql.record;


import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import top.rangming.dt.dt174.controller.admin.record.vo.RecordPagSelectVO;
import top.rangming.dt.dt174.controller.admin.record.vo.RecordPageReqVO;
import top.rangming.dt.dt174.controller.admin.record.vo.RecordPageResVO;
import top.rangming.dt.dt174.dal.dataobject.record.TeachRecordDO;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.dt.framework.mybatis.core.query.LambdaQueryWrapperX;


@Mapper
public interface TeachRecordMapper extends BaseMapperX<TeachRecordDO> {

    default PageResult<TeachRecordDO> selectPage(RecordPagSelectVO reqVO) {
        LambdaQueryWrapperX<TeachRecordDO> queryWrapper = new LambdaQueryWrapperX<TeachRecordDO>()
                .eqIfPresent(TeachRecordDO::getSubjectid, reqVO.getSubjectid())
                .eqIfPresent(TeachRecordDO::getInscode, reqVO.getInscode())
                .eqIfPresent(TeachRecordDO::getStunum, reqVO.getStunum())
                .orderByDesc(TeachRecordDO::getId);
        return selectPage(reqVO, queryWrapper);
    }

    IPage<RecordPageResVO> getPage(IPage<RecordPageResVO> page, @Param("reqVO") RecordPageReqVO reqVO);

}

