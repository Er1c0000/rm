package com.dtsp.monitor.base.common.utils;

import com.spatial4j.core.context.SpatialContext;
import com.spatial4j.core.distance.DistanceUtils;

/**
 *
 *  经纬度计算相关
 * @author xsj
 * @date 2023年08月24日 10:45
 **/
public class TudeUtil {
    private static SpatialContext spatialContext = SpatialContext.GEO;

    /***
     * 两个坐标（经纬度）的距离
     *
     * @param equGislong    经度1
     * @param equGislat     纬度1
     * @param longitude     经度2
     * @param latitude      纬度2
     * @return 返回距离，单位km
     */
    public static double getDistance(String equGislong, String equGislat, String longitude, String latitude) {
        double longitudeD1 = Double.parseDouble(equGislong);
        double latitudeD1 = Double.parseDouble(equGislat);
        double longitudeD2 = Double.parseDouble(longitude);
        double latitudeD2 = Double.parseDouble(latitude);

        return spatialContext.calcDistance(spatialContext.makePoint(longitudeD2, latitudeD2),
                spatialContext.makePoint(longitudeD1, latitudeD1)) * DistanceUtils.DEG_TO_KM;
    }

}
