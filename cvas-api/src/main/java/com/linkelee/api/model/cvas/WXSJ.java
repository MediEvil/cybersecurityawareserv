package com.linkelee.api.model.cvas;

import lombok.Data;

@Data
public class WXSJ {
    private static final long serialVersionUID = 1L;


    //威胁等级
    private String level;

    //数量
    private Integer sumSL;

    /**
     * 默认构造方法,添加此默认构造方法即可解决问题
     * 创建一个新的实例 MyEntity.
     *
     */
    public WXSJ(){
    }

    // 构造方法
    public WXSJ(String dstCountry, int qty) {
        this.level = dstCountry;
        this.sumSL = qty;
    }


}
