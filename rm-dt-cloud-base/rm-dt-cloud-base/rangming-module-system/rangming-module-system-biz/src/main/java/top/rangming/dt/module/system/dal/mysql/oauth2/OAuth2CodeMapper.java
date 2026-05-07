package top.rangming.dt.module.system.dal.mysql.oauth2;

import top.rangming.dt.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.dt.module.system.dal.dataobject.oauth2.OAuth2CodeDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OAuth2CodeMapper extends BaseMapperX<OAuth2CodeDO> {

    default OAuth2CodeDO selectByCode(String code) {
        return selectOne(OAuth2CodeDO::getCode, code);
    }

}
