package top.rangming.dt.dt174.service.record;

import top.rangming.dt.dt174.dal.dataobject.record.TeachRecordDO;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.dt174.controller.admin.record.vo.RecordPageReqVO;
import top.rangming.dt.dt174.controller.admin.record.vo.RecordPageResVO;

import javax.validation.Valid;

public interface RecordService {
   // PageResult<RecordPageResVO> getRecordPage(RecordPageReqVO PageReqVO);

    TeachRecordDO getBaseInfo(String recnum);

//    PageResult<RecordPageResVO> getRecPage(RecordPageReqVO pageVO);

    PageResult<RecordPageResVO> getPage(@Valid RecordPageReqVO pageVO);

    //PageResult<Object> getTeachRecorddtlPage(RecordPageReqVO pageReqVO);
}
