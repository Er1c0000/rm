package top.rangming.gs.dt169.service.record;

import top.rangming.gs.dt169.dal.dataobject.record.TeachRecordDO;
import top.rangming.gs.framework.common.pojo.PageResult;
import top.rangming.gs.dt169.controller.admin.record.vo.RecordPageReqVO;
import top.rangming.gs.dt169.controller.admin.record.vo.RecordPageResVO;
import top.rangming.gs.dt169.dal.dataobject.record.TeachRecorddtlDO;

import javax.validation.Valid;

public interface RecordService {
   // PageResult<RecordPageResVO> getRecordPage(RecordPageReqVO PageReqVO);

    TeachRecordDO getBaseInfo(String recnum);

//    PageResult<RecordPageResVO> getRecPage(RecordPageReqVO pageVO);

    PageResult<RecordPageResVO> getPage(@Valid RecordPageReqVO pageVO);

    //PageResult<Object> getTeachRecorddtlPage(RecordPageReqVO pageReqVO);
}
