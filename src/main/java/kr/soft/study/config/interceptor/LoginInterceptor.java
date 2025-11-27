package kr.soft.study.config.interceptor;

import jakarta.annotation.Nullable;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Slf4j
@Component
public class LoginInterceptor implements HandlerInterceptor {
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {
        log.info("Login preHandle");
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request ,
                                HttpServletResponse response,
                                Object handler,
                                @Nullable Exception ex) throws Exception{
        log.info("Login Interceptor AfterCompletion");
    }

}
