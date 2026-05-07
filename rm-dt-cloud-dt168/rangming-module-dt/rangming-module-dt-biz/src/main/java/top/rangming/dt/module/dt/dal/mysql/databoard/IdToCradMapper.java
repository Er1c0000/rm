package top.rangming.dt.module.dt.dal.mysql.databoard;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * dt_school 表 Mapper 接口（注解方式）
 */
@Mapper
public interface IdToCradMapper {

    /**
     * 根据 id 列表或 district 列表查询去重的 es_enterprise_id
     * @param idList 驾校 id 列表（可为空）
     * @param districtList 区域编码列表（可为空）
     * @return 去重后的es_enterprise_id集合
     */
    @Select({
            "<script>",
            "SELECT DISTINCT es_enterprise_id ",  // 仅修改查询字段为es_enterprise_id
            "FROM dt_school ",
            "WHERE 1=1 ",
            "<if test='idList != null and idList.size() > 0'>",
            "AND id IN ",
            "<foreach collection='idList' item='id' open='(' separator=',' close=')'>",
            "#{id}",
            "</foreach>",
            "</if>",
            "<if test='districtList != null and districtList.size() > 0'>",
            "<choose>",
            "<when test='idList != null and idList.size() > 0'>OR</when>",
            "<otherwise>AND</otherwise>",
            "</choose>",
            "area_id IN ",
            "<foreach collection='districtList' item='district' open='(' separator=',' close=')'>",
            "#{district}",
            "</foreach>",
            "</if>",
            "</script>"
    })
    List<Long> selectEsEnterpriseIdByParams(  // 方法名建议同步修改，更符合语义
                                                @Param("idList") List<Long> idList,
                                                @Param("districtList") List<Long> districtList
    );
}