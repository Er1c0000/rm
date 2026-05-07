package top.rangming.gs.dt169.service.coach;

import java.util.*;
import javax.validation.*;
import top.rangming.gs.dt169.controller.admin.coach.vo.CoachPageReqVO;
import top.rangming.gs.dt169.controller.admin.coach.vo.CoachSaveReqVO;
import top.rangming.gs.dt169.dal.dataobject.coach.CoachDO;
import top.rangming.gs.framework.common.pojo.PageResult;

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
     * @param id 编号
     */
    void deleteCoach(Integer id);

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