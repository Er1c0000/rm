package top.rangming.dt.module.dt.service.coach;

import top.rangming.dt.module.dt.dal.dataobject.regions.RegionsDO;
import top.rangming.dt.module.dt.dal.dataobject.school.SchoolDO;
import top.rangming.dt.module.dt.dal.dataobject.student.StudentDO;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;

import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.Period;
import java.util.*;
import java.util.stream.Collectors;

import top.rangming.dt.module.dt.controller.admin.coach.vo.*;
import top.rangming.dt.module.dt.dal.dataobject.coach.CoachDO;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.pojo.PageParam;
import top.rangming.dt.framework.common.util.object.BeanUtils;

import top.rangming.dt.module.dt.dal.mysql.coach.CoachMapper;

import static top.rangming.dt.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.dt.module.dt.enums.ErrorCodeConstants.*;

/**
 * 教练信息 Service 实现类
 *
 * @author KB
 */
@Service
@Validated
public class CoachServiceImpl implements CoachService {

    @Resource
    private CoachMapper coachMapper;

    @Override
    public Integer createCoach(CoachSaveReqVO createReqVO) {
        // 插入
        CoachDO coach = BeanUtils.toBean(createReqVO, CoachDO.class);
        coachMapper.insert(coach);
        // 返回
        return coach.getId();
    }

    @Override
    public void updateCoach(CoachSaveReqVO updateReqVO) {
        // 校验存在
        validateCoachExists(updateReqVO.getId());
        // 更新
        CoachDO updateObj = BeanUtils.toBean(updateReqVO, CoachDO.class);
        coachMapper.updateById(updateObj);
    }

    @Override
    public void deleteCoach(List<Integer> ids) {
        // 校验存在
        if (!CollectionUtils.isEmpty(ids)) {
            ids.forEach(this::validateCoachExists);
        }
        // 删除
        coachMapper.deleteBatchIds(ids);
    }

    private void validateCoachExists(Integer id) {
        if (coachMapper.selectById(id) == null) {
            throw exception(COACH_NOT_EXISTS);
        }
    }

    @Override
    public CoachDO getCoach(Integer id) {
        // 1. 查询原始数据
        CoachDO coach = coachMapper.selectById(id);
        if (coach == null) {
            return null; // 或抛出异常，根据业务需求处理
        }

        // 2. 计算教龄并设置
        LocalDate currentDate = LocalDate.now();
        // 处理空值：如果getCertdate()为null，使用当前日期
        LocalDate certDate = coach.getCertdate() != null ?
                LocalDate.from(coach.getCertdate()) :
                currentDate;
        int countTeachingAge = calculateTeachingAge(certDate, currentDate);
        coach.setCountTeachingAge(countTeachingAge);

        return coach;
    }

//    @Override
//    public PageResult<CoachDO> getCoachPage(CoachPageReqVO pageReqVO) {
//        return coachMapper.selectPage(pageReqVO);
//    }
    @Override
    public PageResult<CoachDO> getCoachPage(CoachPageReqVO pageReqVO) {
        // 1. 先查询原始数据
        PageResult<CoachDO> pageResult = coachMapper.selectPage(pageReqVO);

        // 2. 获取当前日期
        LocalDate currentDate = LocalDate.now();

        // 3. 对查询结果进行处理，计算教龄并过滤
        List<CoachDO> filteredList = pageResult.getList().stream()
                .map(coach -> {
                    // 处理空值：如果getCertdate()为null，使用当前日期
                    LocalDate certDate = coach.getCertdate() != null ?
                            LocalDate.from(coach.getCertdate()) :
                            currentDate;
                    // 计算教龄
                    int countTeachingAge = calculateTeachingAge(certDate, currentDate);
                    coach.setCountTeachingAge(countTeachingAge); // 假设CoachDO已有该字段
                    return coach;
                })
                .filter(coach -> {
                    // 根据前端参数进行筛选
                    Integer start = pageReqVO.getTeachingAgeStart();
                    Integer end = pageReqVO.getTeachingAgeEnd();

                    // 没有筛选条件，全部保留
                    if (start == null && end == null) {
                        return true;
                    }

                    int age = coach.getCountTeachingAge();
                    boolean startCondition = (start == null) ||
                            (start == 0 ? age >= start : age > start);
                    boolean endCondition = (end == null) || (age <= end);

                    return startCondition && endCondition;
                })
                .collect(Collectors.toList());


        // 注意：这里的total是原始查询的总条数，如果需要返回筛选后的总条数，可改为filteredList.size()
        return new PageResult<>(filteredList, pageResult.getTotal());
    }

    /**
     * 计算教龄（年数）
     */
    private int calculateTeachingAge(LocalDate certDate, LocalDate currentDate) {
        // 新增的 currentDate 空值处理
        if (currentDate == null) {
            currentDate = LocalDate.now();
        }
        if (certDate == null) {
            certDate = LocalDate.now();
        }

        Period period = Period.between(certDate, currentDate);
        return period.getYears();
    }


    @Override
    public List<CoachDO> getCoachList(List<String> coachCodes) {
        // 1. 防御式检查：如果传入列表为空，直接返回空列表
        if (CollectionUtils.isEmpty(coachCodes)) {
            return Collections.emptyList();
        }

        // 2. 构造 LambdaQueryWrapper，使用 in 查询
        List<CoachDO> coachs = coachMapper.selectList(
                new LambdaQueryWrapper<CoachDO>().in(CoachDO::getCoachnum, coachCodes)
        );


        // 3. 调用 ServiceImpl 提供的 list(...) 方法
        return coachs;
    }
    @Override
    public Long countAllCoaches(String[] creditcodeArray) {
        QueryWrapper<CoachDO> wrapper = new QueryWrapper<>();

        if (creditcodeArray != null && creditcodeArray.length > 0) {
            // 条件查询：统计inscode数组匹配的学校数量
            wrapper.in("creditcode", creditcodeArray);
        }

        // 无inscode参数或数组为空时统计所有学校
        return coachMapper.selectCount(wrapper);
    }
}