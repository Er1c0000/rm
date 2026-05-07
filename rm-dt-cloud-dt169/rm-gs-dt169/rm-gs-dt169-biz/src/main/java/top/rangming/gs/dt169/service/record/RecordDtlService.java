package top.rangming.gs.dt169.service.record;

import top.rangming.gs.dt169.controller.admin.record.vo.RecordPageReqVO;
import top.rangming.gs.dt169.controller.admin.record.vo.RecordPageResVO;
import top.rangming.gs.dt169.dal.dataobject.record.TeachRecorddtlDO;
import top.rangming.gs.framework.common.pojo.PageResult;

public interface RecordDtlService {
   // PageResult<RecordPageResVO> getRecordPage(RecordPageReqVO PageReqVO);

    TeachRecorddtlDO getBaseInfo(String recnum);

    PageResult<RecordPageResVO> getRecPage(RecordPageReqVO pageVO);

    //PageResult<Object> getTeachRecorddtlPage(RecordPageReqVO pageReqVO);
}
