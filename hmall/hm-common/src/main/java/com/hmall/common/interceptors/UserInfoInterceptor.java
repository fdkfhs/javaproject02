package com.hmall.common.interceptors;

import cn.hutool.core.util.StrUtil;
import cn.hutool.http.server.HttpServerRequest;
import cn.hutool.http.server.HttpServerResponse;
import com.hmall.common.utils.UserContext;
import org.springframework.web.servlet.HandlerInterceptor;

public class UserInfoInterceptor implements HandlerInterceptor {
    public Boolean preHandle(HttpServerRequest request, HttpServerResponse response,Object handler)throws Exception{
        String userInfo=request.getHeader("user-info");
        if(StrUtil.isNotBlank(userInfo)){
            UserContext.setUser(Long.valueOf(userInfo));
        }
        return true;
    }

    public void afterCompletion(HttpServerRequest request, HttpServerResponse response,Object handler,Exception ex){
        UserContext.removeUser();
    }
}
