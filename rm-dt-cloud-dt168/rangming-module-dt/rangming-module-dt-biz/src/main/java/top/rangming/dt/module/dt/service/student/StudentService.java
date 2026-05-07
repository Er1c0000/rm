package top.rangming.dt.module.dt.service.student;

import java.util.*;
import javax.validation.*;
import top.rangming.dt.module.dt.controller.admin.student.vo.*;
import top.rangming.dt.module.dt.dal.dataobject.student.StudentDO;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.pojo.PageParam;

/**
 * 学员基本信息 Service 接口
 *
 * @author KB
 */
public interface StudentService {

    /**
     * 创建学员基本信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createStudent(@Valid StudentSaveReqVO createReqVO);

    /**
     * 更新学员基本信息
     *
     * @param updateReqVO 更新信息
     */
    void updateStudent(@Valid StudentSaveReqVO updateReqVO);

    /**
     * 删除学员基本信息
     *
     * @param id 编号
     */
    void deleteStudent(Integer id);

    /**
     * 获得学员基本信息
     *
     * @param stunum 编号
     * @return 学员基本信息
     */
    StudentDO getStudent(Integer id);

    /**
     * 获得学员基本信息分页
     *
     * @param pageReqVO 分页查询
     * @return 学员基本信息分页
     */
    PageResult<StudentDO> getStudentPage(StudentPageReqVO pageReqVO);
    PageResult<StudentRespVO> getStudentPageNew(StudentPageReqVO pageReqVO);

    List<StudentDO> getStudentList(List<String> studentCodes);

    StudentDO getByEnrollId(String enrollId);

    Long countAllStudents(String[] creditcodeArray);

    /**
     * 处理JP系统推送的状态通知（更新学员status和pay_status）
     * @param request JP状态推送参数
     */
    void handleJpStatusNotification(JpStatusNotificationReqVO request);


    // ---------------------- 新增：JP报名数据同步方法 ----------------------
    /**
     * 根据JP系统报名数据新增或更新学员
     * @param reqVO 转换后的学员保存请求
     * @return 学员ID（新增返回新ID，更新返回原有ID）
     */
    Integer saveOrUpdateByJpEnroll(StudentSaveReqVO reqVO);
}