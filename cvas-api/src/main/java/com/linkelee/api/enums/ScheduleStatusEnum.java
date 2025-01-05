package com.linkelee.api.enums;


/**
 *  定时任务状态枚举类
 * @author rjt
 */
public enum ScheduleStatusEnum {
    /**
     * 正常
     */
    NORMAL(0),
    /**
     * 暂停
     */
    PAUSE(1);

    private int value;

    ScheduleStatusEnum(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
