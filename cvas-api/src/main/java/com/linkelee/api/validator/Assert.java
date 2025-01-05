package com.linkelee.api.validator;

import com.linkelee.api.exception.OverAllException;
import org.apache.commons.lang.StringUtils;

/**
 * 数据校验
 *
 * @author rjt
 */
public abstract class Assert {

    public static void isBlank(String str, String message) {
        if (StringUtils.isBlank(str)) {
            throw new OverAllException(message);
        }
    }

    public static void isNull(Object object, String message) {
        if (object == null) {
            throw new OverAllException(message);
        }
    }
}
