package com.linkelee.api.annotation;
import java.lang.annotation.*;


/**
 * 需要保存的系统日志的注解
 *
 * @author rjt
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface SysLogSave {

	String value() default "";
}
