package com.heima.common.aspect;

import io.netty.util.internal.ObjectUtil;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Method;
import java.util.Date;

/**
 * 记录系统操作日志AOP
 */
@Component
@Aspect
@Slf4j
public class SysLogAspect {

    /**
     * 切入点表达式
     */
    public static final String POINT_CUT = "execution(* com.heima..controller..*(..))";


    @Around(value = POINT_CUT)
    public Object logAround(ProceedingJoinPoint joinPoint) {
        Object result = null;
        // 获取请求对象
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = requestAttributes.getRequest();
        // 获取请求路径
        String path = request.getRequestURI();
        // 获取ip地址
        String remoteHost = request.getRemoteHost();
        // 获取请求参数
        Object[] args = joinPoint.getArgs();
        // 获取请求方法
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        String methodName = method.toString();
        // 获取目标方法上的ApiOperation注解
        // 判断该注解对象是否为空
        String operation = "";

        String finalArgs = "";
        // 判断参数类型


        // 记录开始时间
        long startTime = System.currentTimeMillis();
        try {
            // 执行方法
            result = joinPoint.proceed(args);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        // 记录结束时间
        long endTime = System.currentTimeMillis();

        // 方法执行时长
        long execTime = endTime - startTime;


        log.info("调用时间:{},请求接口路径:{},请求IP地址:{},方法名称:{},执行时长:{},方法描述:{}",
                new Date(),
                path,
                remoteHost,
                methodName,
                execTime,
                operation);

        return result;
    }
}