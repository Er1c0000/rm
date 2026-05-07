package top.rangming.nrv.module.nrv.admin.service.adl.vehicle;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.apache.poi.util.IOUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;

import org.springframework.validation.annotation.Validated;

import org.springframework.web.client.RestTemplate;
import top.rangming.nrv.module.infra.api.file.FileApi;
import top.rangming.nrv.module.nrv.admin.controller.admin.adl.vehicle.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.vehicle.AdlVehicleDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.mysql.adl.vehicle.AdlVehicleMapper;
import top.rangming.nrv.module.nrv.admin.util.qr.WXMiniAppQR;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 营运车辆信息 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class AdlVehicleServiceImpl implements AdlVehicleService {

    @Resource
    private AdlVehicleMapper adlVehicleMapper;
    @Resource
    private WXMiniAppQR wxMiniAppQR;
    @Resource
    private FileApi fileApi;
    @Resource
    private RestTemplate restTemplate;

    @Value("${rangming.BaiduOCR.APIKEY}")
    private String apiKey;
    @Value("${rangming.BaiduOCR.SECRETKEY}")
    private String secretKey;


    @Override
    public Long createAdlVehicle(AdlVehicleSaveReqVO createReqVO) {
        // 插入
        AdlVehicleDO adlVehicle = BeanUtils.toBean(createReqVO, AdlVehicleDO.class);
        adlVehicleMapper.insert(adlVehicle);
        // 返回
        return adlVehicle.getId();
    }

    @Override
    public void updateAdlVehicle(AdlVehicleSaveReqVO updateReqVO) {
        // 校验存在
        validateAdlVehicleExists(updateReqVO.getId());
        // 更新
        AdlVehicleDO updateObj = BeanUtils.toBean(updateReqVO, AdlVehicleDO.class);
        adlVehicleMapper.updateById(updateObj);
    }

    @Override
    public void deleteAdlVehicle(Long id) {
        // 校验存在
        validateAdlVehicleExists(id);
        // 删除
        adlVehicleMapper.deleteById(id);
    }

    private void validateAdlVehicleExists(Long id) {
        if (adlVehicleMapper.selectById(id) == null) {
            throw exception(ADL_VEHICLE_NOT_EXISTS);
        }
    }

    @Override
    public AdlVehicleDO getAdlVehicle(Long id) {
        return adlVehicleMapper.selectById(id);
    }

    @Override
    public PageResult<AdlVehicleDO> getAdlVehiclePage(AdlVehiclePageReqVO pageReqVO) {
        return adlVehicleMapper.selectPage(pageReqVO);
    }

    @Override
    public Set<String> getVehicleNoListByStatus(Integer status) {
        List<AdlVehicleDO> adlVehicleDOS = adlVehicleMapper.selectList(
                new LambdaQueryWrapper<AdlVehicleDO>().eq(AdlVehicleDO::getStatus, status));
        if(CollUtil.isEmpty(adlVehicleDOS))
            return Collections.emptySet();
        return adlVehicleDOS.stream().map(AdlVehicleDO::getPlateNo).collect(Collectors.toSet());
    }

    @Override
    public AdlVehicleDO getAdlVehicleByPlateNo(String plateNo) {
        return adlVehicleMapper.selectOne(new LambdaQueryWrapper<AdlVehicleDO>()
                .eq(AdlVehicleDO::getPlateNo, plateNo));
    }

    @Override
    public String getVehicleQR(String id) throws IOException {
        String carQRUrl;
        AdlVehicleDO adlVehicle = getAdlVehicleByPlateNo(id);
        if(StrUtil.isEmpty(adlVehicle.getQrUrl())) {
            String accessToekn = wxMiniAppQR.getAccessToken();
            String pageUrl = "subpages/search-detail/search-detail";
            String queryParam = "plateNo=" + adlVehicle.getPlateNo();
            InputStream inputStream = wxMiniAppQR.generateQRCode(accessToekn, pageUrl, queryParam);
            byte[] byteArray = IOUtils.toByteArray(inputStream);
            carQRUrl = fileApi.createFile(byteArray, "carQR-" + adlVehicle.getPlateNo() + ".jpg", "carQR", "image/jpg");
            adlVehicle.setQrUrl(carQRUrl);
            adlVehicleMapper.updateById(adlVehicle);
        }
        else
            carQRUrl = adlVehicle.getQrUrl();
        return carQRUrl;
    }

    @Override
    public List<AdlVehicleDO> getAdlVehiclesByPlateNos(List<String> plateNos) {
        if (CollUtil.isEmpty(plateNos)) {
            return Collections.emptyList();
        }
        return adlVehicleMapper.selectListByPlateNos(plateNos);
    }

    @Override
    public Map<String, Long> getVehicleStats() {
        Long total = adlVehicleMapper.selectTotalCount();
        Long added = adlVehicleMapper.selectAddedCount();
        Long removed = adlVehicleMapper.selectRemovedCount();

        Map<String, Long> result = new HashMap<>();
        result.put("total", total);
        result.put("added", added);
        result.put("removed", removed);
        return result;
    }

    @Override
    public String scanVehicelNo(String imageBase64) {
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            // 1️⃣ 获取 access_token
            String tokenUrl = "https://aip.baidubce.com/oauth/2.0/token"
                    + "?grant_type=client_credentials"
                    + "&client_id=" + apiKey
                    + "&client_secret=" + secretKey;

            HttpPost tokenPost = new HttpPost(tokenUrl);
            tokenPost.setHeader("Content-Type", "application/json");

            try (CloseableHttpResponse tokenResp = httpClient.execute(tokenPost)) {
                String tokenResult = EntityUtils.toString(tokenResp.getEntity(), StandardCharsets.UTF_8);
                ObjectMapper mapper = new ObjectMapper();
                Map<String, Object> tokenMap = mapper.readValue(tokenResult, Map.class);
                String accessToken = (String) tokenMap.get("access_token");
                if (accessToken == null) {
                    System.err.println("获取 access_token 失败：" + tokenResult);
                    return null;
                }

                // 2️⃣ 调用车牌识别接口
                String ocrUrl = "https://aip.baidubce.com/rest/2.0/ocr/v1/license_plate?access_token=" + accessToken;
                HttpPost ocrPost = new HttpPost(ocrUrl);
                ocrPost.setHeader("Content-Type", "application/x-www-form-urlencoded");

                String param = "image=" + URLEncoder.encode(imageBase64, StandardCharsets.UTF_8.name());
                ocrPost.setEntity(new StringEntity(param));

                try (CloseableHttpResponse ocrResp = httpClient.execute(ocrPost)) {
                    String ocrResult = EntityUtils.toString(ocrResp.getEntity(), StandardCharsets.UTF_8);

                    JsonNode root = mapper.readTree(ocrResult);
                    JsonNode wordsResult = root.path("words_result");
                    if (wordsResult.size() > 0 && wordsResult.has("number")) {
                        return wordsResult.path("number").asText();
                    } else {
                        System.err.println("未识别到车牌：" + ocrResult);
                        return null;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}