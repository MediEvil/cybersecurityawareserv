package com.linkelee.api.request.cvas;

import lombok.Data;

import java.util.Date;

/**
 * @ClassName: GetBjbgExcelRequest
 * @Description: TODO
 * @Author: LY
 * @Date: 2021/11/15 17:22
 * @Version: v1.0
 */
@Data
public class GetBjbgExcelRequest {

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



}
