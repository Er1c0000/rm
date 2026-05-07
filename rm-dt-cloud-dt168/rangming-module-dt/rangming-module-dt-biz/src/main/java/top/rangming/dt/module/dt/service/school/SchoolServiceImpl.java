package top.rangming.dt.module.dt.service.school;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import top.rangming.dt.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.dt.module.dt.controller.admin.qualityevaluation.vo.QualityEvaluationPageReqVO;
import top.rangming.dt.module.dt.dal.dataobject.accident.AccidentDO;
import top.rangming.dt.module.dt.dal.dataobject.qualityevaluation.QualityEvaluationDO;
import top.rangming.dt.module.dt.dal.dataobject.student.StudentDO;
import top.rangming.dt.module.dt.dal.mysql.accident.AccidentMapper;
import top.rangming.dt.module.dt.dal.mysql.qualityevaluation.QualityEvaluationMapper;
import top.rangming.dt.module.dt.dal.mysql.student.StudentMapper;
import top.rangming.dt.module.dt.service.qualityevaluation.QualityEvaluationService;
import top.rangming.dt.module.dt.util.SecureApiHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;

import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import top.rangming.dt.module.dt.controller.admin.school.vo.*;
import top.rangming.dt.module.dt.dal.dataobject.school.SchoolDO;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.util.object.BeanUtils;

import top.rangming.dt.module.dt.dal.mysql.school.SchoolMapper;

import static top.rangming.dt.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.dt.module.dt.enums.ErrorCodeConstants.*;

/**
 * 培训机构表，即驾校 Service 实现类
 *
 * @author KB
 */
@Slf4j
@Service
@Validated
public class SchoolServiceImpl implements SchoolService {

    @Resource
    private SchoolMapper schoolMapper;
    @Resource
    private StudentMapper studentMapper;
    @Resource
    private QualityEvaluationMapper qualityEvaluationMapper;
    @Resource
    private AccidentMapper accidentMapper;

    // 注入质量评估服务
    @Resource
    private QualityEvaluationService qualityEvaluationService;

    @Override
    public SchoolDO getByName(String schoolName){

        return schoolMapper.selectOne(
                new LambdaQueryWrapper<SchoolDO>()
                        .eq(SchoolDO::getSchoolname, schoolName)
        );
    }

    @Override
    public SchoolDO getByEsEnterpriseId(Integer EsEnterpriseId){
        return schoolMapper.selectOne(
                new LambdaQueryWrapper<SchoolDO>()
                        .eq(SchoolDO::getEsEnterpriseId, EsEnterpriseId)
        );
    }

    @Override
    public Integer createSchool(SchoolSaveReqVO createReqVO) {
        // 插入
        SchoolDO school = BeanUtils.toBean(createReqVO, SchoolDO.class);
        schoolMapper.insert(school);
        // 返回
        return school.getId();
    }

    @Override
    public void updateSchool(SchoolSaveReqVO updateReqVO) {
        // 校验存在
        validateSchoolExists(updateReqVO.getId());
        //打印vo对象数据
        log.info(updateReqVO.toString());
        // 更新
        SchoolDO updateObj = BeanUtils.toBean(updateReqVO, SchoolDO.class);
        schoolMapper.updateById(updateObj);
    }

    @Override
    public void deleteSchool(Integer id) {
        // 校验存在
        validateSchoolExists(id);
        // 删除
        schoolMapper.deleteById(id);
    }

    private void validateSchoolExists(Integer id) {
        if (schoolMapper.selectById(id) == null) {
            throw exception(SCHOOL_NOT_EXISTS);
        }
    }

    @Override
    public SchoolDO getSchool(Integer id) {
        return schoolMapper.selectById(id);
    }

    @Override
    public Integer  getJPschoolId(Integer id){

        SchoolDO school = schoolMapper.selectById(id);
        String creditcode = school.getCreditcode() ;
        log.info(
                "拿到对应驾校的credit: " + creditcode
        );
        //然后根据creditcode拿到JP系统的对应的驾校Id
        // 请求JP系统
        String url = "https://jp.rangming.top/webServer/api/supp/getDriveInfo";
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("creditcode", creditcode);


        String jsonBody = null;
        try {
            jsonBody = objectMapper.writeValueAsString(paramMap);
        } catch (JsonProcessingException e) {
            log.error("JSON序列化失败", e);
            throw new RuntimeException("参数转换异常", e);
        }
        String response = SecureApiHelper.doPost(url, jsonBody);
        Map<String, Object> jsonRes = null;
        try {
            jsonRes = new ObjectMapper().readValue(response, Map.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }


        log.info("JP系统响应内容：\n{}", jsonRes);
        Integer driveId = (Integer) jsonRes.get("driveId");
        log.info("获取到的 driveId: {}", driveId);


        return driveId;
    }

    @Override
    public PageResult<SchoolDO> getSchoolPage(SchoolPageReqVO pageReqVO) {
        // 1. 查询所有符合条件的数据（使用新增的selectAll方法）

        return  schoolMapper.selectPage(pageReqVO);

    }


    @Override
    public PageResult<SchoolDO> getSchoolAll(SchoolPageReqVO pageReqVO) {
        // 1. 查询所有符合条件的数据（使用新增的selectAll方法）
        List<SchoolDO> allData = schoolMapper.selectAll(pageReqVO);

        // 2. 构造PageResult，包含全部数据和总条数
        return new PageResult<>(
                allData,          // 所有数据列表
                (long) allData.size()  // 总记录数
        );
    }



//    @Override
//        public PageResult<SchoolDO> getSchoolPageNew(SchoolPageReqVO pageReqVO) {
//            // 查询获取驾校列表
//        PageResult<SchoolDO> schools = schoolMapper.selectPage(pageReqVO);
//        log.info(schools.toString());
//        log.info("执行查询驾校列表的service层代码！");
//
//        List<SchoolDO> schoolList = schools.getList();
//        if (schoolList.isEmpty()) {
//            return schools;
//        }
//
//        // 从请求参数中获取基准坐标（当前位置）
//        Double baseLatitude = pageReqVO.getLatitude();
//        Double baseLongitude = pageReqVO.getLongitude();
//
//        // 如果基准坐标存在，则计算所有驾校的距离
//        if (baseLatitude != null && baseLongitude != null) {
//            for (SchoolDO school : schools.getList()) {
//                log.info("单个驾校数据" + school.toString());
//
//                // 直接从SchoolDO获取经纬度字段
//                Double schoolLongitude = school.getLongitude();
//                Double schoolLatitude = school.getLatitude();
//
//                // 检查经纬度是否有效
//                if (schoolLongitude != null && schoolLatitude != null) {
//                    // 计算距离（单位：千米）
//                    double distance = calculateDistance(
//                            baseLatitude, baseLongitude,
//                            schoolLatitude, schoolLongitude
//                    );
//                    // 手动四舍五入到两位小数
//                    double roundedDistance = Math.round(distance * 100) / 100.0;
//                    // 设置格式化后的距离
//                    school.setDistance(roundedDistance);
//
//                    log.info("距离：{}", distance);
//                } else {
//                    log.warn("驾校ID: {} 经纬度数据不完整，无法计算距离", school.getId());
//                }
//            }
//        }
//
//        // 3. 批量查询质量评估数据并计算通过率
//        addPassRatesToSchools(schoolList);
//        return schools;
//    }
    @Override
    public PageResult<SchoolDO> getSchoolPageNew(SchoolPageReqVO pageReqVO) {
        // 获取距离筛选参数
        Double lessThanDistance = pageReqVO.getLessThanDistance();
        Integer sort = pageReqVO.getSort();
        //创建一个空的list
        List<SchoolDO> schoolList= new ArrayList<>();
        //创建一个空的PageResult
        PageResult<SchoolDO> schools= new PageResult<>();
        if (lessThanDistance != null&&sort ==null){

            schools = schoolMapper.selectPage(pageReqVO);
            schoolList = schools.getList();
        }else if(lessThanDistance == null&&sort==null){//sort为null,lessThanDistance为空
            // 查询获取驾校列表
            schools = schoolMapper.selectPage(pageReqVO);
            schoolList = schools.getList();
        }
        else if(lessThanDistance == null&&sort!=null){
             //执行sort查询
            // 执行sort查询，按科目通过率排序
            Page<SchoolDO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
            IPage<SchoolDO> resultPage = schoolMapper.selectByPassRate(page, pageReqVO, sort);
            schools = new PageResult<>(
                    resultPage.getRecords(),
                    resultPage.getTotal()
            );
            schoolList = schools.getList();

        }
        else if(lessThanDistance != null&&sort!=null){

            Page<SchoolDO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
            IPage<SchoolDO> resultPage = schoolMapper.selectByPassRate(page, pageReqVO, sort);
            schools = new PageResult<>(
                    resultPage.getRecords(),
                    resultPage.getTotal()
            );
            schoolList = schools.getList();
        }


        // 从请求参数中获取基准坐标（当前位置）
        Double baseLatitude = pageReqVO.getLatitude();
        Double baseLongitude = pageReqVO.getLongitude();


        // 如果基准坐标存在，则计算所有驾校的距离
        if (baseLatitude != null && baseLongitude != null) {
            for (SchoolDO school : schoolList) {
                log.info("单个驾校数据" + school.toString());

                // 直接从SchoolDO获取经纬度字段
                Double schoolLongitude = school.getLongitude();
                Double schoolLatitude = school.getLatitude();

                log.info("小程序段获取的用户经纬度"+baseLongitude+"_____"+baseLatitude);
                log.info("驾校经纬度"+schoolLongitude+"_____"+schoolLatitude);
                // 检查经纬度是否有效
                if (schoolLongitude != null && schoolLatitude != null) {
                    // 计算距离（单位：千米）
                    double distance = calculateDistance(
                            baseLatitude, baseLongitude,
                            schoolLatitude, schoolLongitude
                    );
                    // 手动四舍五入到两位小数
                    double roundedDistance = Math.round(distance * 100) / 100.0;
                    // 设置格式化后的距离
                    school.setDistance(roundedDistance);

                    log.info("11111111111111根据经纬度计算得出的距离：{}", distance);
                } else {
                    log.warn("驾校ID: {} 经纬度数据不完整，无法计算距离", school.getId());
                    // 经纬度不完整时，设置一个无效距离（方便后续筛选排除）
                    school.setDistance(null);
                }
            }

            // 如果传递了距离筛选参数，则进行筛选
            if (lessThanDistance != null) {
                log.info("传递了lessThanDistance参数的情况");
                List<SchoolDO> filteredList = new ArrayList<>();
                for (SchoolDO school : schoolList) {
                    Double distance = school.getDistance();
                    // 只保留距离有效且小于筛选值的驾校
                    if (distance != null && distance < lessThanDistance) {
                        filteredList.add(school);
                    }
                }
                // 更新分页结果中的列表
                schools.setList(filteredList);
                // 更新分页结果中的总条数
                schools.setTotal(Long.valueOf(filteredList.size()));
            }else {
                // 显式保留原始数据（可选，主要用于日志和可读性）
                log.info("未传递lessThanDistance，返回所有计算距离后的驾校数据，共{}条", schoolList.size());
                log.info("没有传递lessThanDistance参数");
                // 无需修改list和total，保持原始查询结果
            }
            // 新增逻辑：当sort为空时，按距离升序排序
            if (sort == null) {
                log.info("sort为空，按距离升序排序");
                List<SchoolDO> sortedList = schools.getList();
                // 排序：距离不为null的在前，按距离升序；距离为null的在后
                sortedList.sort((s1, s2) -> {
                    Double d1 = s1.getDistance();
                    Double d2 = s2.getDistance();

                    // 处理null值，让null排在后面
                    if (d1 == null && d2 == null) return 0;
                    if (d1 == null) return 1;
                    if (d2 == null) return -1;

                    // 按距离升序排序
                    return Double.compare(d1, d2);
                });
                schools.setList(sortedList);
            }
        }

        // 3. 批量查询质量评估数据并计算通过率
        addPassRatesToSchools(schools.getList());

        return schools;
    }
    @Override
    public List<SchoolDO> getSchoolList(List<String> schoolCodes) {
        // 1. 防御式检查：如果传入列表为空，直接返回空列表
        if (CollectionUtils.isEmpty(schoolCodes)) {
            return Collections.emptyList();
        }

        // 2. 构造 LambdaQueryWrapper，使用 in 查询
        List<SchoolDO> schools = schoolMapper.selectList(
                new LambdaQueryWrapper<SchoolDO>().in(SchoolDO::getInscode, schoolCodes)
        );


        // 3. 调用 ServiceImpl 提供的 list(...) 方法
        return schools;
    }

    @Override
    public void updateSchool_Register(String schoolname, Integer syncStatus) {
        log.info("跨模块调用成功，监听器，成功调用dt模块");
        log.info(schoolname);
        log.info(String.valueOf(syncStatus));
        // 选择性更新单个字段
//        schoolMapper.updateSchool_Register(schoolname, syncStatus);
    }
//    @Override
//    public Long countAllSchools(String[] inscodeArray){
//        QueryWrapper<SchoolDO> wrapper = new QueryWrapper<>();
//
//        if (inscodeArray != null && inscodeArray.length > 0) {
//            // 条件查询：统计inscode数组匹配的学校数量
//            wrapper.in("inscode", inscodeArray);
//        }
//
//        // 无inscode参数或数组为空时统计所有学校
//        return schoolMapper.selectCount(wrapper);
//    }


//    @Override
//    public List<String> getInscodeBySchoolIds(List<Long> school) {
//        if (school == null || school.isEmpty()) {
//            return Collections.emptyList();
//        }
//        return schoolMapper.selectInscodeBySchoolIds(school);
//    }

//    @Override
//    public List<String> getInscodeByAreaIds(List<Long> region) {
//        if (region == null || region.isEmpty()) {
//            return Collections.emptyList();
//        }
//        return schoolMapper.selectInscodeByAreaIds(region);
//    }

    /**
     * 计算两个经纬度坐标之间的距离（Haversine公式）
     * @param lat1 第一个点的纬度
     * @param lon1 第一个点的经度
     * @param lat2 第二个点的纬度
     * @param lon2 第二个点的经度
     * @return 距离（千米）
     */
    private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371; // 地球半径（千米）

        // 将角度转换为弧度
        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);

        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return R * c; // 最终距离（千米）
    }

    // 新增方法：为驾校列表添加通过率
    private void addPassRatesToSchools(List<SchoolDO> schoolList) {
        // 3.1 提取所有驾校ID
        List<Integer> schoolIds = schoolList.stream()
                .map(SchoolDO::getId)
                .collect(Collectors.toList());

        // 3.2 批量查询这些驾校的质量评估数据
        QualityEvaluationPageReqVO qualityReq = new QualityEvaluationPageReqVO();
        qualityReq.setSchoolIds(schoolIds); // 需在QualityEvaluationPageReqVO中添加该字段
        qualityReq.setPageSize(Integer.MAX_VALUE); // 查询所有数据
        PageResult<QualityEvaluationDO> qualityPage = qualityEvaluationService.getQualityEvaluationPage(qualityReq);

        // 3.3 按驾校ID分组质量数据
        Map<Integer, List<QualityEvaluationDO>> qualityMap = qualityPage.getList().stream()
                .collect(Collectors.groupingBy(QualityEvaluationDO::getSchoolId));

        // 3.4 为每个驾校计算并设置通过率
        for (SchoolDO school : schoolList) {
            List<QualityEvaluationDO> evaluations = qualityMap.getOrDefault(school.getId(), Collections.emptyList());
            calculateAndSetPassRate(school, evaluations);
        }
    }

    // 新增方法：计算单个驾校的科二/科三平均通过率
    private void calculateAndSetPassRate(SchoolDO school, List<QualityEvaluationDO> evaluations) {
        // 修改后：新增科一、科四的列表
        List<BigDecimal> subject1Rates = new ArrayList<>();
        List<BigDecimal> subject2Rates = new ArrayList<>();
        List<BigDecimal> subject3Rates = new ArrayList<>();
        List<BigDecimal> subject4Rates = new ArrayList<>();

        for (QualityEvaluationDO eval : evaluations) {
            String type = eval.getType();
            String passRateStr = eval.getPassRate();
            if (passRateStr == null || passRateStr.isEmpty()) {
                continue;
            }

            // 转换通过率为数字（去除%）
            BigDecimal rate = new BigDecimal(passRateStr.replace("%", ""));

            // 修改后：新增科一、科四的判断
            if (type.equals("科一")) {
                subject1Rates.add(rate);
            } else if (type.equals("科二")) {
                subject2Rates.add(rate);
            } else if (type.equals("科三")) {
                subject3Rates.add(rate);
            } else if (type.equals("科四")) {
                subject4Rates.add(rate);
            }
        }

        // 修改后：新增科一、科四的设置
        school.setSubject1PassRate(calculateAverage(subject1Rates));
        school.setSubject2PassRate(calculateAverage(subject2Rates));
        school.setSubject3PassRate(calculateAverage(subject3Rates));
        school.setSubject4PassRate(calculateAverage(subject4Rates));
    }

    // 新增方法：计算平均值（保留两位小数）
    private String calculateAverage(List<BigDecimal> rates) {
        if (rates.isEmpty()) {
            return null; // 无数据时返回null
        }

        BigDecimal sum = rates.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal avg = sum.divide(
                new BigDecimal(rates.size()),
                2, // 保留两位小数
                RoundingMode.HALF_UP // 四舍五入
        );
        return avg + "%";
    }
    @Override
    public StudentStatisticsRespVO getStudentStatistics(int schoolId) {
        SchoolDO school = schoolMapper.selectById(schoolId);
        if (school == null) {
            throw exception(SCHOOL_NOT_EXISTS);
        }

        // 2. 获取驾校的 creditcode（关键：用 creditcode 关联学生）
        String schoolCreditcode = school.getCreditcode();
        if (StrUtil.isBlank(schoolCreditcode)) {
            StudentStatisticsRespVO emptyResp = new StudentStatisticsRespVO();
            emptyResp.setSexDistribution(new ArrayList<>()); // 无信用代码，返回空统计
            return emptyResp;
        }

        // 3. 用 creditcode 查询学生
        QueryWrapper<StudentDO> studentQuery = new QueryWrapper<>();
        studentQuery.eq("creditcode", schoolCreditcode); // 核心：通过 creditcode 关联
        List<StudentDO> students = studentMapper.selectList(studentQuery);

        // 4. 计算性别分布
        StudentStatisticsRespVO respVO = new StudentStatisticsRespVO();
        respVO.setSexDistribution(calculateSexDistribution(students));

        // 5. 计算年龄分布
        respVO.setAgeDistribution(calculateAgeDistribution(students));

        // 6. 计算包括车型占比
        respVO.setCarTypeDistribution(calculateTrainTypeDistribution(students)); // 新增车型分布

        return respVO;

    }

    //统计驾校平均通过率、事故率和违法率
    @Override
    public SchoolRateStatRespVO statSchoolRates(int schoolId) {
        // 1. 校验驾校存在
        SchoolDO school = schoolMapper.selectById(schoolId);
        if (school == null) {
            throw exception(SCHOOL_NOT_EXISTS);
        }

        // 2. 计算平均通过率
        Double avgPassRate = calculateAvgPassRate(schoolId);

        // 3. 计算平均事故率和违法率
        Map<String, Double> accidentRates = calculateAvgAccidentAndViolationRates(schoolId);

        // 4. 封装结果
        SchoolRateStatRespVO result = new SchoolRateStatRespVO();
        result.setAvgPassRate(avgPassRate);
        result.setAvgAccidentRate(accidentRates.get("avgAccidentRate"));
        result.setAvgViolationRate(accidentRates.get("avgViolationRate"));
        return result;
    }
    //计算性别分布
    private List<SexDistributionVO> calculateSexDistribution(List<StudentDO> students) {
        // 1 处理无学生数据场景
        if (CollUtil.isEmpty(students)) {
            return new ArrayList<>();
        }

        // 2 统计各性别的人数（按sex编码分组：1=男，2=女，null=未知）
        Map<Integer, Long> sexCountMap = students.stream()
                .collect(Collectors.groupingBy(
                        StudentDO::getSex, // 按性别编码分组
                        Collectors.counting() // 统计每组人数
                ));

        // 3 总人数（用于计算占比）
        long totalCount = students.size();

        // 4 组装分布结果（按“男性→女性→未知”的固定顺序，提升前端展示一致性）
        List<SexDistributionVO> sexDistribution = new ArrayList<>();
        // ① 男性（编码1）
        addSexDistributionItem(sexDistribution, 1, "男性", sexCountMap.getOrDefault(1, 0L), totalCount);
        // ② 女性（编码2）
        addSexDistributionItem(sexDistribution, 2, "女性", sexCountMap.getOrDefault(2, 0L), totalCount);
        // ③ 未知（编码null，处理sex为null的情况）
        long unknownCount = totalCount - sexCountMap.getOrDefault(1, 0L) - sexCountMap.getOrDefault(2, 0L);
        addSexDistributionItem(sexDistribution, null, "未知", unknownCount, totalCount);

        return sexDistribution;

    }
    /**
     * 封装性别分布子项（抽取工具方法，避免重复代码）
     * @param distributionList 最终的分布列表
     * @param sexCode 性别编码
     * @param sexName 性别名称
     * @param count 该性别人数
     * @param totalCount 总人数
     */
    private void addSexDistributionItem(List<SexDistributionVO> distributionList,
                                        Integer sexCode, String sexName, Long count, long totalCount) {
        SexDistributionVO item = new SexDistributionVO();
        item.setSexCode(sexCode);
        item.setSexName(sexName);
        item.setCount(count);
        // 计算占比（保留1位小数，避免除0异常）
        double percentage = totalCount == 0 ? 0.0 : NumberUtil.round((count * 100.0) / totalCount, 1).doubleValue();
        item.setPercentage(percentage);
        distributionList.add(item);
    }

    /**
     * 计算年龄分布（仅基于出生年份和报名年份计算，避免完整日期解析错误）
     */
    private List<AgeDistributionVO> calculateAgeDistribution(List<StudentDO> students) {
        long[] rangeCounts = new long[6]; // 6个区间计数器
        long validAgeCount = 0; // 有效年龄人数

        if (CollUtil.isNotEmpty(students)) {
            for (StudentDO student : students) {
                // 1. 从身份证提取出生年份（仅4位年份）
                Integer birthYear = extractBirthYearFromIdCard(student.getCardNumber());
                // 2. 获取报名时间的年份
                LocalDateTime applyDateTime = student.getApplydate();

                // 校验无效数据（出生年份为空或报名时间为空）
                if (birthYear == null || applyDateTime == null) {
                    continue;
                }
                int applyYear = applyDateTime.getYear(); // 报名年份

                // 3. 计算报名时年龄（年份差）
                int applyAge = applyYear - birthYear;
                // 过滤明显不合理的年龄（如负数或超过150岁）
                if (applyAge < 0 || applyAge > 150) {
                    continue;
                }

                validAgeCount++; // 计入有效人数

                // 4. 按左闭右开区间归类
                if (applyAge >= 18 && applyAge < 20) {
                    rangeCounts[0]++;
                } else if (applyAge >= 20 && applyAge < 26) {
                    rangeCounts[1]++;
                } else if (applyAge >= 26 && applyAge < 35) {
                    rangeCounts[2]++;
                } else if (applyAge >= 35 && applyAge < 50) {
                    rangeCounts[3]++;
                } else if (applyAge >= 50 && applyAge < 63) {
                    rangeCounts[4]++;
                } else if (applyAge >= 63) {
                    rangeCounts[5]++;
                }
                // 未满18岁的自动排除
            }
        }

        // 组装6个区间结果
        List<AgeDistributionVO> ageDistribution = new ArrayList<>();
        String[] rangeNames = {"18-20岁", "20-26岁", "26-35岁", "35-50岁", "50-63岁", "63岁及以上"};

        for (int i = 0; i < rangeNames.length; i++) {
            AgeDistributionVO item = new AgeDistributionVO();
            item.setAgeRange(rangeNames[i]);
            item.setCount(rangeCounts[i]);
            // 计算占比（保留1位小数）
            item.setPercentage(validAgeCount == 0 ? 0.0
                    : NumberUtil.round((rangeCounts[i] * 100.0) / validAgeCount, 1).doubleValue());
            ageDistribution.add(item);
        }

        return ageDistribution;
    }

    /**
     * 从身份证提取出生年份（仅4位年份，避免完整日期解析错误）
     */
    private Integer extractBirthYearFromIdCard(String idCard) {
        if (StrUtil.isBlank(idCard)) {
            return null;
        }

        String yearStr;
        try {
            if (idCard.length() == 18) {
                // 18位身份证：第7-10位是年份（yyyy）
                yearStr = idCard.substring(6, 10);
            } else if (idCard.length() == 15) {
                // 15位身份证：第7-8位是年份后两位（yy），补全为19yy
                yearStr = "19" + idCard.substring(6, 8);
            } else {
                // 身份证长度无效（非15/18位）
                return null;
            }

            // 校验年份是否为4位数字，且在合理范围（1900-2023年）
            int birthYear = Integer.parseInt(yearStr);
            if (birthYear < 1900 || birthYear > 2023) {
                return null;
            }

            return birthYear;
        } catch (Exception e) {
            // 捕获截取失败、非数字、格式错误等异常
            return null;
        }
    }

    /**
     * 计算占比（保留1位小数）
     */
    private double calculatePercentage(long count, long totalCount) {
        if (totalCount == 0) {
            return 0.0;
        }
        return NumberUtil.round((count * 100.0) / totalCount, 1).doubleValue();
    }

    /**
     * 计算报考车型分布
     */
    private List<CarTypeDistributionVO> calculateTrainTypeDistribution(List<StudentDO> students) {
        if (CollUtil.isEmpty(students)) {
            return new ArrayList<>();
        }

        // 1. 统计各车型的人数（按实际存在的traintype值分组）
        Map<String, Long> typeCountMap = students.stream()
                .map(StudentDO::getTraintype) // 提取traintype字段
                .collect(Collectors.groupingBy(
                        // 对null值特殊处理为"未知车型"，避免分组键为null
                        type -> type == null ? "未知车型" : type,
                        Collectors.counting()
                ));

        // 2. 计算总人数（用于占比）
        long totalCount = students.size();

        // 3. 组装车型分布结果（按车型名称排序，提升可读性）
        return typeCountMap.entrySet().stream()
                .sorted(Map.Entry.comparingByKey()) // 按车型代码/名称排序
                .map(entry -> {
                    CarTypeDistributionVO item = new CarTypeDistributionVO();
                    item.setTrainType(entry.getKey()); // 车型代码（或"未知车型"）
                    item.setCount(entry.getValue());
                    // 计算占比（保留1位小数）
                    item.setPercentage(NumberUtil.round(
                            (entry.getValue() * 100.0) / totalCount, 1
                    ).doubleValue());
                    return item;
                })
                .collect(Collectors.toList());
    }

    /**
     * 计算平均通过率
     */
    private Double calculateAvgPassRate(Integer schoolId) {
        List<QualityEvaluationDO> evaluations = qualityEvaluationMapper.selectList(
                new LambdaQueryWrapperX<QualityEvaluationDO>()
                        .eq(QualityEvaluationDO::getSchoolId, schoolId)
                        .isNotNull(QualityEvaluationDO::getPassRate)
        );

        if (CollUtil.isEmpty(evaluations)) {
            return 0.00;
        }

        double totalRate = 0.0;
        int count = 0;
        for (QualityEvaluationDO evaluation : evaluations) {
            try {
                String passRateStr = evaluation.getPassRate();
                if (StrUtil.isNotBlank(passRateStr)) {
                    // 移除百分号并转换为数字
                    double rate = Double.parseDouble(passRateStr.replace("%", ""));
                    totalRate += rate;
                    count++;
                }
            } catch (NumberFormatException e) {
                log.warn("解析通过率失败，evaluationId={}, 原始值={}", evaluation.getId(), evaluation.getPassRate());
            }
        }

        return count > 0
                ? new BigDecimal(totalRate / count).setScale(2, RoundingMode.HALF_UP).doubleValue()
                : 0.00;
    }

    /**
     * 计算平均事故率和违法率
     */
    private Map<String, Double> calculateAvgAccidentAndViolationRates(Integer schoolId) {
        List<AccidentDO> accidents = accidentMapper.selectList(
                new LambdaQueryWrapperX<AccidentDO>()
                        .eq(AccidentDO::getSchoolId, schoolId)
        );

        Map<String, Double> result = new HashMap<>(2);
        if (CollUtil.isEmpty(accidents)) {
            result.put("avgAccidentRate", 0.00);
            result.put("avgViolationRate", 0.00);
            return result;
        }

        double totalAccidentRate = 0.0;
        double totalViolationRate = 0.0;
        int accidentCount = 0;
        int violationCount = 0;

        for (AccidentDO accident : accidents) {
            // 处理事故率
            try {
                String accidentRateStr = accident.getRateOfAccident();
                if (StrUtil.isNotBlank(accidentRateStr)) {
                    double rate = Double.parseDouble(accidentRateStr.replace("%", ""));
                    totalAccidentRate += rate;
                    accidentCount++;
                }
            } catch (NumberFormatException e) {
                log.warn("解析事故率失败，accidentId={}, 原始值={}", accident.getId(), accident.getRateOfAccident());
            }

            // 处理违法率
            try {
                String violationRateStr = accident.getRateOfViolation();
                if (StrUtil.isNotBlank(violationRateStr)) {
                    double rate = Double.parseDouble(violationRateStr.replace("%", ""));
                    totalViolationRate += rate;
                    violationCount++;
                }
            } catch (NumberFormatException e) {
                log.warn("解析违法率失败，accidentId={}, 原始值={}", accident.getId(), accident.getRateOfViolation());
            }
        }

        // 保留两位小数
        double avgAccident = accidentCount > 0
                ? new BigDecimal(totalAccidentRate / accidentCount).setScale(2, RoundingMode.HALF_UP).doubleValue()
                : 0.00;
        double avgViolation = violationCount > 0
                ? new BigDecimal(totalViolationRate / violationCount).setScale(2, RoundingMode.HALF_UP).doubleValue()
                : 0.00;

        result.put("avgAccidentRate", avgAccident);
        result.put("avgViolationRate", avgViolation);
        return result;
    }
    @Override
    public Long countAllSchools(String[] creditcodeArray){
        QueryWrapper<SchoolDO> wrapper = new QueryWrapper<>();

        if (creditcodeArray != null && creditcodeArray.length > 0) {
            // 条件查询：统计creditcode数组匹配的学校数量
            wrapper.in("creditcode", creditcodeArray);
        }

        // 无creditcode参数或数组为空时统计所有学校
        return schoolMapper.selectCount(wrapper);
    }


    @Override
    public List<String> getCreditcodesBySchoolIds(List<Long> school) {
        if (school == null || school.isEmpty()) {
            return Collections.emptyList();
        }
        return schoolMapper.selectCreditcodesBySchoolIds(school);
    }

    @Override
    public List<String> getCreditcodesByAreaIds(List<Long> region) {
        if (region == null || region.isEmpty()) {
            return Collections.emptyList();
        }
        return schoolMapper.selectCreditcodesByAreaIds(region);
    }

}