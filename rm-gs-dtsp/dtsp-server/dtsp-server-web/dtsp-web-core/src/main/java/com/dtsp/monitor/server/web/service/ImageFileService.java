package com.dtsp.monitor.server.web.service;

import com.dtsp.monitor.server.web.common.response.RestResult;
import com.dtsp.monitor.server.web.response.ImageResponse;
import org.springframework.web.multipart.MultipartFile;

public interface ImageFileService {


    RestResult<ImageResponse> uploadImage(String type, MultipartFile video);

}
