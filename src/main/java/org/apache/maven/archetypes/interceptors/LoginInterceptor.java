package org.apache.maven.archetypes.interceptors;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.maven.archetypes.utils.JwtUtil;
import org.apache.maven.archetypes.utils.ThreadLocalUtil;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Map;

@Component
public class LoginInterceptor implements HandlerInterceptor {
        //拦截器
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
    throws Exception {
        //令牌验证
        String token = request.getHeader("Authorization");

        //验证token
        try{
            Map<String, Object> claims = JwtUtil.parseToken(token);

            //把业务数据save into threadLocal
            ThreadLocalUtil.set(claims);

        //放行
            return true;
        }catch(Exception e){
            response.setStatus(401);
            return false;
        }

    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
            //清除Threadlocal得数据，防止内存泄露
            ThreadLocalUtil.remove();
    }
}
