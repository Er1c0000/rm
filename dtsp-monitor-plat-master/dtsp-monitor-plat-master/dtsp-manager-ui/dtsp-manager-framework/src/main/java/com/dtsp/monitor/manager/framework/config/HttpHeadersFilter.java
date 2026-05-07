/*
package com.dtsp.monitor.manager.framework.config;

import org.springframework.stereotype.Component;

import javax.servlet.*;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

*/
/**
 * @Description TODO
 * @Author mlx99
 * @Date 2025/6/22 下午1:56
 * @Version 1.0
 *//*

@Component
public class HttpHeadersFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletResponse res = (HttpServletResponse) response;
        res.setHeader("X-Frame-Options", "DENY");
        res.setHeader("X-XSS-Protection", "1; mode=block");
        res.setHeader("Content-Security-Policy", "default-src 'self'");
        // 其他缺失的响应头也可以在这里添加
        chain.doFilter(request, response);
    }

}
*/
