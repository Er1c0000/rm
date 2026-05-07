package top.rangming.nrv.module.system.api.customcategory;

import top.rangming.nrv.framework.mybatis.config.RequestDataHelper;
import top.rangming.nrv.module.system.api.customcategory.dto.Customcategoryvalue;
import top.rangming.nrv.module.system.dal.mysql.customcategory.dynamicmapper.ServicetableCustomcategoryvalueMapper;

import java.util.*;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;



@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class CustomcategoryvaluesApiImpl implements CustomcategoryvaluesApi{


    @Resource
    private ServicetableCustomcategoryvalueMapper servicetableCustomcategoryvalueMapper;

    @Override
    public List<Customcategoryvalue> getCustomcategoryvaluesByDataIds(Collection<Long> dataIds,String serviceTableName) {
//        String service_table_name = "erp_finance_payment";
        try {
            RequestDataHelper.setRequestData(new HashMap<String, Object>() {{
                // 新增参数控制表后缀
                put("service_table_name", serviceTableName); // 明确指定访问2019表
            }});
            return servicetableCustomcategoryvalueMapper.selectListByDataIds(dataIds);

        } finally {
            RequestDataHelper.removeRequestData();
        }
        // 创建三个模拟实例（根据实际字段调整参数）
    }
    @Override
    public void createCustomcategoryvalues(List<Customcategoryvalue> customcategoryvalueList) {
        String service_table_name = "erp_finance_payment";
        try {
            RequestDataHelper.setRequestData(new HashMap<String, Object>() {{
                // 新增参数控制表后缀
                put("service_table_name", service_table_name); // 明确指定访问2019表
            }});
            servicetableCustomcategoryvalueMapper.insertBatch(customcategoryvalueList);
        } finally {
            RequestDataHelper.removeRequestData();
        }
    }
}
