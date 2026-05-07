package com.dtsp.monitor.data.system.pub.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.domain.DtDevice;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * 计时终端Mapper接口
 *
 * @author sh
 * @date 2024-06-24
 */
@Repository
public interface DtDeviceMapper extends BaseMapper<DtDevice> {
    /**
     * 查询计时终端
     *
     * @param id 计时终端主键
     * @return 计时终端
     */
    public DtDevice selectDtDeviceById(Long id);

    /**
     * 查询计时终端列表
     *
     * @param dtDevice 计时终端
     * @return 计时终端集合
     */
    public List<DtDevice> selectDtDeviceList(DtDevice dtDevice);

    /**
     * 新增计时终端
     *
     * @param dtDevice 计时终端
     * @return 结果
     */
    public int insertDtDevice(DtDevice dtDevice);

    /**
     * 修改计时终端
     *
     * @param dtDevice 计时终端
     * @return 结果
     */
    public int updateDtDevice(DtDevice dtDevice);

    /**
     * 删除计时终端
     *
     * @param id 计时终端主键
     * @return 结果
     */
    public int deleteDtDeviceById(Integer id);

    /**
     * 批量删除计时终端
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtDeviceByIds(String[] ids);


    DtDevice queryByImei(@Param("imei")String imei);


    DtDevice queryByDevnum(@Param("devnum")String devnum);


    DtDevice  queryByDevnumCarnum(@Param("devnum")String devnum,@Param("carnum")String carnum);


    /**
     * @Author liuchuanping
     * @Description //解除绑定
     * @Date 2024/07/22 16:56
     * @Param * @param null
     * @return * @return {@link null }
     **/
    Integer changeBindStatus(Integer id);

    /**
     * @Author liuchuaning
     * @Description 计时终端解除备案
     * @Date 2024/07/23 11:02
     * @Param * @param null
     * @return * @return {@link null }
     **/
    int changeSyncStatuss(Integer id);
}
