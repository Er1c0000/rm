package top.rangming.gs.dt169.exceptionHandler;

import javax.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * 全局异常处理器
 */
@Slf4j
//@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 捕获所有未处理的异常
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleException(HttpServletRequest request, Exception ex) {
        // 获取请求信息
        String method = request.getMethod();
        String uri = request.getRequestURI();
        String query = request.getQueryString();
        String fullUrl = uri + (query != null ? "?" + query : "");

        // 打印异常日志
        log.error("[全局异常] 请求 URL: {}, 方法: {}, 异常: {}", fullUrl, method, ex.getMessage(), ex);

        // 构建统一响应
        Map<String, Object> body = new HashMap<>();
        body.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        body.put("error", "Internal Server Error");
        body.put("message", ex.getMessage());
        body.put("path", uri);

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }

//    /**
//     * 可以额外针对业务异常单独处理
//     */
//    @ExceptionHandler(BusinessException.class)
//    public ResponseEntity<Map<String, Object>> handleBusinessException(HttpServletRequest request, BusinessException ex) {
//        String method = request.getMethod();
//        String uri = request.getRequestURI();
//        String query = request.getQueryString();
//        String fullUrl = uri + (query != null ? "?" + query : "");
//
//        log.warn("[业务异常] 请求 URL: {}, 方法: {}, 异常: {}", fullUrl, method, ex.getMessage(), ex);
//
//        Map<String, Object> body = new HashMap<>();
//        body.put("status", HttpStatus.BAD_REQUEST.value());
//        body.put("error", "Business Error");
//        body.put("message", ex.getMessage());
//        body.put("path", uri);
//
//        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
//    }
}
