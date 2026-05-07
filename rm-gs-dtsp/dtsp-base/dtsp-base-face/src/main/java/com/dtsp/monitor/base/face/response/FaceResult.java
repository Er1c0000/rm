/**
  * Copyright 2024 json.cn 
  */
package com.dtsp.monitor.base.face.response;

import lombok.Data;

import java.util.List;

/**
 * Auto-generated: 2024-07-15 10:57:11
 *
 * @author json.cn (i@json.cn)
 * @website http://www.json.cn/
 */
@Data
public class FaceResult {

    private SourceImageFace source_image_face;
    /**
     * 人脸对比结果
     */
    private List<FaceMatches> face_matches;


    @Data
    public static class SourceImageFace{
        private Box box;
    }

    @Data
    public static class FaceMatches{
        private Box box;
        /**
         * 对比结果值 < 0.98 则非同一个人
         */
        private Double similarity;
    }

}