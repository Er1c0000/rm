package top.rangming.dt.module.dt.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import org.springframework.util.StringUtils;
import top.rangming.dt.module.dt.controller.admin.coursewares.vo.ShDriveCourseDetail;
import top.rangming.dt.module.dt.controller.admin.coursewares.vo.WaresDTO;
import top.rangming.dt.module.dt.controller.admin.databoard.dto.DataBoardDTO;
import top.rangming.dt.module.dt.controller.admin.databoard.vo.DataBoardVO;

/**
 * 封装：系统远程调用工具类
 */
public class Invoker {

    // 1. JP系统接口配置（仅保留基础路径和接口名，参数由SecureApiHelper内部处理）
    private static final String JP_API_BASE_URL = "https://jp.rangming.top/webServer/api/";
//    private static final String JP_API_BASE_URL = "http://localhost:6109/api/";
    private static final String JP_WARES_API = "ware/save";
    private static final String JP_DATABOARD_API = "databoard/select";

    /**
     * 新增：处理WaresDTO类型的跨系统调用（返回操作是否成功）
     * @param waresDTO 传入的WaresDTO类型参数
     * @return 操作是否成功（true：成功，false：失败）
     * @throws Exception 调用过程中的异常
     */
    public static boolean invokeWares(WaresDTO waresDTO) throws Exception {
        // 1. 构建业务参数并序列化为JSON
        String businessJson = JSON.toJSONString(waresDTO);

        // 2. 调用SecureApiHelper.doPost（使用基础路径+wares接口路径）
        String fullApiUrl = JP_API_BASE_URL + JP_WARES_API;
        String decryptedData = SecureApiHelper.doPost(fullApiUrl, businessJson);

        // 3. 处理返回结果（检查空值）
        if (StringUtils.isEmpty(decryptedData)) {
            throw new Exception("Wares接口返回空的data字段");
        }

        // 4. 判断是否包含错误信息（参考成功案例的错误判断方式）
        if (decryptedData.contains("\"error\"")) {
            throw new Exception("Wares接口调用失败：" + decryptedData);
        }

        // 5. 直接解析返回的JSON为ShDriveCourseDetail对象（无需外层result字段）
        ShDriveCourseDetail courseDetail;
        try {
            courseDetail = JSONObject.parseObject(decryptedData, ShDriveCourseDetail.class);
        } catch (Exception e) {
            throw new Exception("Wares接口返回值解析为ShDriveCourseDetail失败：" + decryptedData, e);
        }

        // 6. 检查id是否非空（Long类型），非空则表示成功
        Long id = courseDetail.getId();
        return id != null;

    }
    /**
     * 新增：处理DataBoardDTO类型的跨系统调用（返回DataBoardVO）
     * @param dataBoardDTO 传入的DataBoardDTO类型参数
     * @return 解析后的DataBoardVO对象
     * @throws Exception 调用过程中的异常
     */
    public static DataBoardVO invokeDataBoard(DataBoardDTO dataBoardDTO) throws Exception {
        // 1. 构建业务参数并序列化为JSON
        String businessJson = JSON.toJSONString(dataBoardDTO);

        // 2. 调用SecureApiHelper.doPost（拼接完整URL）
        String fullApiUrl = JP_API_BASE_URL + JP_DATABOARD_API;
        String decryptedData = SecureApiHelper.doPost(fullApiUrl, businessJson);

        // 3. 处理返回结果（检查空值）
        if (StringUtils.isEmpty(decryptedData)) {
            throw new Exception("数据看板接口返回空的data字段");
        }

        // 4. 判断是否包含错误信息（复用错误判断逻辑）
        if (decryptedData.contains("\"error\"")) {
            throw new Exception("数据看板接口调用失败：" + decryptedData);
        }

        // 5. 解析返回的JSON为DataBoardVO对象
        DataBoardVO dataBoardVO;
        try {
            dataBoardVO = JSONObject.parseObject(decryptedData, DataBoardVO.class);
        } catch (Exception e) {
            throw new Exception("数据看板接口返回值解析为DataBoardVO失败：" + decryptedData, e);
        }

        // 6. 返回解析后的结果对象
        return dataBoardVO;
    }

}
