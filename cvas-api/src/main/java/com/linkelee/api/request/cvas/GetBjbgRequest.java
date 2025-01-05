package com.linkelee.api.request.cvas;

import lombok.Data;

import java.util.Date;

/**
 * @ClassName: GetBjbgRequest
 * @Description: TODO
 * @Author: LY
 * @Date: 2021/11/15 14:51
 * @Version: v1.0
 */
@Data
public class GetBjbgRequest {
    /**
     *抓包时间上限
     */
    private Date sniffTimeBefore;
    /**
     *抓包时间下限
     */
    private Date sniffTimeAfter;
    /**
     *使用的协议
     */
    private String protocol;
    /**
     *威胁内容
     */
    private String threat;
    /**
     * 分页页数
     */
    private Integer page;

    /**
     * 显示条数
     */
    private Integer limit;


}
