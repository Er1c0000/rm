package top.rangming.dt.module.dt.service.record;

import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.module.dt.controller.admin.record.vo.RecordPageReqVO;
import top.rangming.dt.module.dt.controller.admin.record.vo.RecordPageResVO;
import top.rangming.dt.module.dt.dal.dataobject.record.TeachRecorddtlDO;
import top.rangming.dt.module.dt.dal.dataobject.record.TeachTimeDO;

public interface RecordService {
   // PageResult<RecordPageResVO> getRecordPage(RecordPageReqVO PageReqVO);

    TeachRecorddtlDO getBaseInfo(String recnum);

    PageResult<RecordPageResVO> getRecPage(RecordPageReqVO pageVO);

    //PageResult<Object> getTeachRecorddtlPage(RecordPageReqVO pageReqVO);
}
