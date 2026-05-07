package top.rangming.dt.module.dt.service.coach;

import java.util.*;
import javax.validation.*;
import top.rangming.dt.module.dt.controller.admin.coach.vo.*;
import top.rangming.dt.module.dt.dal.dataobject.coach.CoachDO;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.pojo.PageParam;

/**
 * 教练信息 Service 接口
 *
 * @author KB
 */
public interface CoachService {

    /**
     * 创建教练信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createCoach(@Valid CoachSaveReqVO createReqVO);

    /**
     * 更新教练信息
     *
     * @param updateReqVO 更新信息
     */
    void updateCoach(@Valid CoachSaveReqVO updateReqVO);

    /**
     * 删除教练信息
     *
     * @param ids 编号
     */
    void deleteCoach(List<Integer> ids);

    /**
     * 获得教练信息
     *
     * @param id 编号
     * @return 教练信息
     */
    CoachDO getCoach(Integer id);

    /**
     * 获得教练信息分页
     *
     * @param pageReqVO 分页查询
     * @return 教练信息分页
     */
    PageResult<CoachDO> getCoachPage(CoachPageReqVO pageReqVO);

    List<CoachDO> getCoachList(List<String> coachCodes);

    Long countAllCoaches(String[] creditcodeArray);
}