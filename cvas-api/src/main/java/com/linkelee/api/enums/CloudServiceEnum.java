package com.linkelee.api.enums;

/**
 * 云服务商枚举类
 * @author rjt
 */
public enum CloudServiceEnum {
    /**
     * 七牛云
     */
    QINIU(1),
    /**
     * 阿里云
     */
    ALIYUN(2),
    /**
     * 腾讯云
     */
    QCLOUD(3);

    private int value;

    CloudServiceEnum(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
