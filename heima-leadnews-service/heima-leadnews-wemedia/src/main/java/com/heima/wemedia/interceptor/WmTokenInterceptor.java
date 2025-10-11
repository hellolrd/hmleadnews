package com.heima.wemedia.interceptor;

import com.heima.model.wemedia.pojos.WmUser;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Enumeration;

import static com.heima.utils.thread.WmThreadLocalUtil.WM_USER_THREAD_LOCAL;

public class WmTokenInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String userId = request.getHeader("userId");
        WmUser wmUser = new WmUser();
        if (userId != null)
        wmUser.setId(Integer.valueOf(userId));
        WM_USER_THREAD_LOCAL.set(wmUser);
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
       WM_USER_THREAD_LOCAL.remove();
    }
}
