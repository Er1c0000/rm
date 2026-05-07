package top.rangming.gs.dt169.api;

import top.rangming.gs.dt169.dal.mysql.coach.CoachMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

@Slf4j
@Service
public class CoachApiServiceImpl implements CoachApi{
    @Autowired
    private CoachMapper coachMapper;

    @Override
    public String updateCoach_Register(@RequestParam("id") Integer id,
                                        @RequestParam("syncStatus") Integer syncStatus) {
//        log.info("跨模块调用成功，监听器，成功调用dt模块");
        log.info(String.valueOf(id));
        log.info(String.valueOf(syncStatus));
        // 选择性更新单个字段
        coachMapper.updateCoach_Register(id, syncStatus);
        log.info("更新成功");
        return "OK";
    }

}
