package com.linkelee.biz.redis;

/**
 * Redis所有Keys
 *
 * @author rjt
 */
public class RedisKeys {

    public static String getSysConfigKey(String key){
        return "sys:config:" + key;
    }
}
