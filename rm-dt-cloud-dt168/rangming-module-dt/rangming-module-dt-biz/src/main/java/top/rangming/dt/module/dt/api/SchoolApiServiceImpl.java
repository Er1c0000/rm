package top.rangming.dt.module.dt.api;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;
import top.rangming.dt.module.dt.controller.admin.school.vo.SchoolSaveReqVO;
import top.rangming.dt.module.dt.dal.mysql.school.SchoolMapper;
@Slf4j
@Service
public class SchoolApiServiceImpl {
    /**
     * 注入 SchoolService 实例，用于处理与培训机构（驾校）相关的业务逻辑。
     * 通过 @Resource 注解实现自动装配。
     */

    @Autowired
    private SchoolMapper schoolMapper;

    public String updateSchool_Register(@RequestParam("creditcode") String creditcode,
                                      @RequestParam("syncStatus") Integer syncStatus) {
//      log.info("跨模块调用成功，监听器，成功调用dt模块");
        log.info(String.valueOf(creditcode));
        log.info(String.valueOf(syncStatus));
        // 选择性更新单个字段
        schoolMapper.updateSchool_Register(creditcode, syncStatus);
        log.info("更新成功");
        return "OK";
    }


    public boolean existsByCreditCode(@RequestParam("creditcode") String creditcode) {
        log.info("查询学校是否存在：creditcode={}", creditcode);
        // 调用Mapper查询该信用代码的记录数
        Integer count = schoolMapper.countByCreditCode(creditcode);
        // 存在返回true，否则返回false
        return count != null && count > 0;
    }

    public void saveSchool(SchoolSaveReqVO schoolSaveVO) {
        log.info("保存新学校信息：{}", schoolSaveVO);
        // 调用Mapper插入新记录
        schoolMapper.insertSchool(schoolSaveVO);
        log.info("学校信息保存成功");
    }

}
