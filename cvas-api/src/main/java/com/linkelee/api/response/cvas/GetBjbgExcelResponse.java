package com.linkelee.api.response.cvas;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @ClassName: GetBjbgExcelResponse
 * @Description: TODO
 * @Author: LY
 * @Date: 2021/11/15 17:31
 * @Version: v1.0
 */
@Data
public class GetBjbgExcelResponse {

    @ExcelProperty("抓包时间")
    private Date sniffTime;

    @ExcelProperty("源IP")
    private String srcIp;

    @ExcelProperty("源地区")
    private String srcCountry;

    @ExcelProperty("目的IP")
    private String dstIp;

    @ExcelProperty("目的地区")
    private String dstCountry;

    @ExcelProperty("使用协议")
    private String protocol;

    @ExcelProperty("威胁事件")
    private String threat;

    @ExcelProperty("事件类型")
    private String threatType;

    @ExcelProperty("协议等级")
    private String threatLevel;

}
