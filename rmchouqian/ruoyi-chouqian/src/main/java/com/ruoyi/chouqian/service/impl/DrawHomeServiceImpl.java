package com.ruoyi.chouqian.service.impl;

import com.ruoyi.chouqian.config.WeightConfig;
import com.ruoyi.chouqian.domain.DrawCandidate;
import com.ruoyi.chouqian.mapper.DrawCandidateMapper;
import com.ruoyi.chouqian.domain.*;
import com.ruoyi.chouqian.mapper.*;
import com.ruoyi.chouqian.service.IDrawHomeService;
import com.ruoyi.chouqian.utils.LocalDateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 抽签Service业务层处理
 *
 * @author Rena
 * @date 2025-07-17
 */
@Service
public class DrawHomeServiceImpl implements IDrawHomeService {
    @Autowired
    private ProjectMapper projectMapper;
    @Autowired
    private CandiCateMapper candiCateMapper;
    @Autowired
    private CandidateMapper candidateMapper;
    @Autowired
    private DrawResultMapper drawResultMapper;
    @Autowired
    private WeightConfigService weightConfigService;
    @Autowired
    private DrawCandidateMapper drawCandidateMapper;

    //保存方法 - 修改为处理新的数据格式
    @Transactional
    public void save(List<Map<String, Object>> requestData){
        for (Map<String, Object> map : requestData) {
            Project p = new Project();
            p.setProjectId((String)map.get("projectId"));
            List<Project> pList = projectMapper.selectProjectList(p);

            if (pList == null || pList.isEmpty()) {
                System.out.println("项目ID：" + p.getProjectId() + " 未找到对应项目");
                continue;
            }

            p = pList.get(0); // 获取查询到的项目信息
            System.out.println("项目名称：" + p.getProjectName());

            if (pList == null || pList.isEmpty()) {
                continue;
            }
            p= pList.get(0);

            // 获取候选人ID列表 - 使用Stream处理类型转换
            List<?> tempIds = (List<?>) map.get("id");
            List<Long> candidateIds = new ArrayList<>();
            if (tempIds != null) {
                candidateIds = tempIds.stream()
                        .map(obj -> obj instanceof Integer ? ((Integer) obj).longValue() : (Long) obj)
                        .collect(Collectors.toList());
            }

            DrawResult dr = new DrawResult();
            dr.setProjectId(p.getProjectId());
            dr.setProjectName(p.getProjectName());
            //设置当前日期
            dr.setDrawTime(new Date());
            dr.setIsSupplement(0L); // 默认不是补抽
            dr.setCreateBy(SecurityUtils.getUsername());
            dr.setCreateTime(new Date());
            dr.setDelFlag(0L);
            dr.setDrawCount(Long.valueOf(candidateIds.size())); // 抽取总人数
            drawResultMapper.insertDrawResult(dr);
            System.out.println("抽签结果ID："+dr.getId());


            // 将被抽中的候选人详细信息存入DrawCandidate表
            String cate = (String) map.get("cate");
            Long cateId = ((Integer) map.get("cateId")).longValue();

            for (Long candidateId : candidateIds) {
                DrawCandidate dc = new DrawCandidate();
                dc.setProjectId(p.getProjectId());
                dc.setCandidateId(candidateId);

                // 获取候选人详细信息
                Candidate c = candidateMapper.selectCandidateById(candidateId);
                if (c != null) {
                    dc.setName(c.getName());
                    dc.setSex(String.valueOf(c.getSex()));
                    dc.setDepartment(c.getDepartment());
                    dc.setPosition(c.getPosition());
                    dc.setPhone(c.getPhone());
                    dc.setDrawDate(new Date());
                    drawCandidateMapper.insertDrawCandidate(dc);
                }
            }
        }
    }


    @Override
    public List<Map<String, Object>> draw(String pId,Long cid, Integer count) {
        // 参数校验
        if (pId == null || pId.trim().isEmpty()) {
            throw new RuntimeException("项目ID不能为空");
        }
        if (cid == null) {
            throw new RuntimeException("类别ID不能为空");
        }
        if (count == null || count <= 0) {
            throw new RuntimeException("抽签数量必须大于0");
        }
        Project p=new Project();
        // 将pid装换位
        p.setProjectId(pId);
        List<Project> pList = projectMapper.selectProjectList(p);

        if (pList == null) return Collections.emptyList();
        p= pList.get(0);
        //获取类别
        CandiCate candiCate = candiCateMapper.selectCandiCateById(cid);
        if (candiCate == null) {
            throw new RuntimeException("未找到指定的类别");
        }
        String cate = candiCate.getCate();


        //常用的map
        Map<Long, Integer> userDrawCount = new HashMap<>();
        Map<Long, Integer> timeCount = new HashMap<>();
        Map<Long, Candidate> users = new HashMap<>();
        int allCount = 0;//统计池子有多少人
        Candidate candidate=new Candidate();
        candidate.setCate(cate);
        List<Candidate> candis=candidateMapper.selectCandidateList(candidate);
        for (Candidate cand : candis) {
            users.put(cand.getId(),cand);
            userDrawCount.put(cand.getId(),0);
            allCount++;
        }

        DrawCandidate drawCandidate=new DrawCandidate();
        drawCandidate.setProjectId(pId);
        List<DrawCandidate> history = drawCandidateMapper.selectDrawCandidateList(drawCandidate);
        for (DrawCandidate dc : history) {
            userDrawCount.put(dc.getCandidateId(), userDrawCount.getOrDefault(dc.getCandidateId(), 0) + 1);
        }

        // 查询历史抽签结果，统计每个人最近一次被抽中是几天前
        for (DrawCandidate dc : history) {
            if(userDrawCount.get(dc.getCandidateId()) != 0) {
                if(dc.getDrawDate() != null) { // 确保有时间字段
                    int daysBetween = LocalDateUtils.getDaysBetween(dc.getDrawDate());
                    if(timeCount.get(dc.getCandidateId()) == null) {
                        timeCount.put(dc.getCandidateId(), daysBetween);
                    } else {
                        int dayOld = timeCount.get(dc.getCandidateId());
                        timeCount.put(dc.getCandidateId(), (daysBetween < dayOld) ? daysBetween : dayOld);
                    }
                }
            }
        }

        int maxDays;
        if (!timeCount.isEmpty()) {
            maxDays = Collections.max(timeCount.values());
        } else {
            maxDays =0;
        }
        for (Long id : users.keySet()) {
            if(timeCount.get(id) ==null) {
                timeCount.put(id, maxDays+1);
            }
        }
        Map<Long, Integer> weightDraw = normalizeMap(userDrawCount,allCount,true);
        Map<Long, Integer> weightTime = normalizeMap(timeCount,allCount,false);

        //获取权重配置
        WeightConfig weightConfig = weightConfigService.getCurrentConfig();

        Map<Long, Integer> finalWeight=new HashMap<>();
        for(Long key : weightDraw.keySet()) {
            int drawWeightComponent = (int) (weightDraw.get(key) * weightConfig.getDrawCountWeight());
            int timeWeightComponent = (int) (weightTime.get(key) * weightConfig.getTimeIntervalWeight());
            int sum = drawWeightComponent + timeWeightComponent;
            finalWeight.put(key,sum==0?1:sum) ;
        }

        //从下面列表抽取
        List<Long> userId=new ArrayList<>();
        for(Long key : weightDraw.keySet()) {
            for(int i=0;i<finalWeight.get(key);i++) {
                userId.add(key);
            }
        }

        //进行抽取
        Set<Long> selected = new HashSet<>();
        Random random = new Random();
        for(int i=1;i<=count;i++) {
            int randomVal = random.nextInt(userId.size());
            selected.add(userId.get(randomVal));
            userId.removeIf(id -> id.equals(userId.get(randomVal)));
        }
        // 保存抽签结果并返回详细信息
        List<Map<String, Object>> resultList = new ArrayList<>();
        for (Long uid : selected) {
            Map<String, Object> map = new HashMap<>();
            Candidate cand=users.get(uid);
            map.put("projectId",pId);
            map.put("projectName",p.getProjectName());
            map.put("cateId",cid);
            map.put("cate",cate);

            map.put("uid",uid);
            map.put("department", cand.getDepartment());
            map.put("name", cand.getName());
            map.put("phone", cand.getPhone());
            map.put("remark", cand.getRemark());
            if (count==1){
                map.put("isSupplement",1);
            }
            resultList.add(map);
        }
        return resultList;

    }

    @Override
    public Map<String, Object> supplement(List<Map<String, Object>> resu, Long uId) {
        // 添加输入参数检查
        if (resu == null || resu.isEmpty()) {
            throw new RuntimeException("补抽候选人列表不能为空");
        }

        if (resu.get(0) == null) {
            throw new RuntimeException("补抽候选人信息不能为空");
        }

        List<Long> ids = new ArrayList<>();
        for (Map<String, Object> map : resu) {
            Object idObj = map.get("id");
            if (idObj instanceof Long) {
                ids.add((Long) idObj);
            } else if (idObj instanceof Integer) {
                ids.add(((Integer) idObj).longValue());
            }
        }
        Long newId=null;
        List<Map<String, Object>> newResu = new ArrayList<>();
        do {
            Object projectIdObj = resu.get(0).get("projectId");
            String projectId = (String) projectIdObj;

            Object cateIdObj = resu.get(0).get("cateId");
            Long cateId = null;
            if (cateIdObj instanceof Long) {
                cateId = (Long) cateIdObj;
            } else if (cateIdObj instanceof Integer) {
                cateId = ((Integer) cateIdObj).longValue();
            }

            newResu = this.draw(projectId, cateId, 1);
            Object newIdObj = newResu.get(0).get("id");
            if (newIdObj instanceof Long) {
                newId = (Long) newIdObj;
            } else if (newIdObj instanceof Integer) {
                newId = ((Integer) newIdObj).longValue();
            }
        } while (ids.contains(newId));

        return newResu.get(0);
    }



    // 归一化方法
    private Map<Long, Integer> normalizeMap(Map<Long, Integer> originalMap,int allCount, boolean reverse) {
        allCount*=5;//映射范围是基数的五倍
        Map<Long, Integer> resultMap = new HashMap<>();
        if (originalMap.isEmpty()) return resultMap;

        // 1. 获取原始值的范围
        int minVal = Collections.min(originalMap.values());
        int maxVal = Collections.max(originalMap.values());
        int range = maxVal - minVal;

        // 2. 处理反转逻辑和归一化计算
        for (Map.Entry<Long, Integer> entry : originalMap.entrySet()) {
            long userId = entry.getKey();
            int value = entry.getValue();

            // 反转处理（如果需要）
            if (reverse) {
                value = maxVal - value;  // 将小值变为大值
            }

            // 归一化计算（0-allCount范围）
            int normalizedValue;
            if (range == 0) {
                // 所有值相等时设为allCount/2（中间值）
                normalizedValue = allCount/2;
            } else {
                // 线性映射到0-100范围
                double size = allCount;
                normalizedValue = (int) Math.round((value - minVal) * size / range);

                // 确保边界值准确
                if (normalizedValue < 0) normalizedValue = 0;
                if (normalizedValue > allCount) normalizedValue = allCount;
            }

            resultMap.put(userId, normalizedValue);
        }

        return resultMap;
    }
}