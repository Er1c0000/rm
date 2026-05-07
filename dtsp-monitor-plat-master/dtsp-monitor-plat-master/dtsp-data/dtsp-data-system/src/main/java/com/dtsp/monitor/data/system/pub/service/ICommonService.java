package com.dtsp.monitor.data.system.pub.service;

import com.dtsp.monitor.data.system.pub.Vo.ImageResponse;
import com.dtsp.monitor.data.system.pub.Vo.RestResult;
import org.springframework.web.multipart.MultipartFile;

public interface ICommonService {


    /**
     * @param type  10-学员头像,11-学员指纹,12-教练员头像,13-教练员指纹,14-考核员头像,15-考核员指纹,16-安全员头像,17-安全员指纹,18-教练车图片,19-招生点照片,20-资格证书图片,21-声纹文件,22-电子培训部分记录表PDF文件,23-网络远程学习过程照片,24-课堂教学过程照片,25-模拟教学过程照片,26-视频文件,27-训练场地图片,28-机构logo图片,29-转学申请图片,30-退学申请图片
     * @param file 文件对象
     * @return
     */
    RestResult<ImageResponse> uploadImage(String type, MultipartFile file);

    /**
     *
     * @param changeType 类型：car=教练车,coach=教练,device=设备,examine=考核员,regions=教学区域,school=机构,security=安全员,student=学员
     * @param ids 对应自增序号，逗号,隔开
     * @param syncStatus 备案状态：2=已备案（备案成功）,4=打回待重新备案
     * @param reason 拉入/移出原因
     * @return
     */
    int changeSyncStatus(String changeType, String ids, Integer syncStatus,String reason);

    /**
     *
     * @param changeType 类型：car=教练车,coach=教练,device=设备,examine=考核员,regions=教学区域,school=机构,security=安全员,student=学员,transferCar=转入车辆,transferCoach=转入教练
     * @param ids 对应自增序号，逗号,隔开
     * @param checkStatus 审核状态：1=审核通过,2=审核不通过
     * @param reason 拉入/移出原因
     * @return
     */
    int changeCheckStatus(String changeType, String ids, Integer checkStatus,String reason);

    /**
     *
     * @param changeType 类型：car=教练车,coach=教练,device=设备,examine=考核员,regions=教学区域,school=机构,security=安全员,student=学员
     * @param ids 对应自增序号，逗号,隔开
     * @param blackStatus 拉黑状态：0=未拉黑,1=已拉黑
     * @param reason 拉入/移出原因
     * @return
     */
    int changeBlackStatus(String changeType, String ids, Integer blackStatus,String reason);


    /**
     *
     * @param changeType 类型：car=教练车,coach=教练,device=设备,examine=考核员,regions=教学区域,school=机构,security=安全员,student=学员
     * @param ids 对应自增序号，逗号,隔开
     * @param newbusistatus 新经营状态
     * @param reason 变更原因
     * @return
     */
    int changeBusistatus(String changeType, String ids, Integer newbusistatus,String reason);

}
