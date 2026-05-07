package top.rangming.dt.dt174.service.record;

import top.rangming.dt.dt174.controller.admin.record.vo.RecordPageReqVO;
import top.rangming.dt.dt174.controller.admin.record.vo.RecordPageResVO;
import top.rangming.dt.dt174.dal.dataobject.record.TeachRecorddtlDO;
import top.rangming.dt.framework.common.pojo.PageResult;

public interface RecordDtlService {
   // PageResult<RecordPageResVO> getRecordPage(RecordPageReqVO PageReqVO);

    TeachRecorddtlDO getBaseInfo(String recnum);

    PageResult<RecordPageResVO> getRecPage(RecordPageReqVO pageVO);

    //PageResult<Object> getTeachRecorddtlPage(RecordPageReqVO pageReqVO);
}
