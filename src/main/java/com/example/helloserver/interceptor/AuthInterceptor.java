package com.example.helloserver.interceptor;

import org.springframework.web.servlet.HandlerInterceptor;
// 把 javax 换成 jakarta
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

/**
 * 登录鉴权拦截器
 * 拦截/api/开头的接口，校验Authorization Header
 */
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 1. 从Header获取登录凭证
        String authorization = request.getHeader("Authorization");

        // 2. 未携带凭证，直接拦截返回401 JSON
        if (authorization == null || authorization.trim().isEmpty()) {
            response.setContentType("application/json;charset=utf-8");
            PrintWriter writer = response.getWriter();
            String errorJson = "{\"code\":401,\"msg\":\"登录凭证已缺失或过期,请重新登录\",\"data\":null}";
            writer.write(errorJson);
            writer.flush();
            writer.close();
            return false;
        }

        // 3. 携带凭证，放行
        return true;
    }
}