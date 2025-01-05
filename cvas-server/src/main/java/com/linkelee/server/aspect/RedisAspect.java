package com.linkelee.server.aspect;
import com.linkelee.api.exception.OverAllException;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;


/**
 * Redis切面处理类
 *
 * @author rjt
 */
@Aspect
@Configuration
@Slf4j
public class RedisAspect {
    //是否开启redis缓存  true开启   false关闭
    @Value("${spring.redis.open: true}")
    private boolean open;

    @Around("execution(* com.linkelee.api.util.RedisUtils.*(..))")
    public Object around(ProceedingJoinPoint point) throws Throwable {
        Object result = null;
        if(open){
            try{
                result = point.proceed();
            }catch (Exception e){
                log.error("redis connect is erro", e);
                throw new OverAllException("Redis server is down");
            }
        }
        return result;
    }
}
