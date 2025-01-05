package com.linkelee.api.util;

import java.util.HashMap;


/**
 * Map工具类
 *
 * @author rjt
 */
public class MapUtils extends HashMap<String, Object> {

    @Override
    public MapUtils put(String key, Object value) {
        super.put(key, value);
        return this;
    }
}
