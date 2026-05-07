package top.rangming.gs.dt169.dal.mysql.record;


import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import top.rangming.gs.dt169.controller.admin.record.vo.RecordPagSelectVO;
import top.rangming.gs.dt169.controller.admin.record.vo.RecordPageReqVO;
import top.rangming.gs.dt169.controller.admin.record.vo.RecordPageResVO;
import top.rangming.gs.dt169.dal.dataobject.record.TeachRecordDO;
import top.rangming.gs.dt169.dal.dataobject.record.TeachRecorddtlDO;
import top.rangming.gs.framework.common.pojo.PageResult;
import top.rangming.gs.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.gs.framework.mybatis.core.query.LambdaQueryWrapperX;

import java.util.List;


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

