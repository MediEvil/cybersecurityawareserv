package com.linkelee.api.request.area;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


@Data
@ApiModel(value = "地址管理")
public class AreaRequest {

    @ApiModelProperty(value = "地址")
    private String address;

    @ApiModelProperty(value = "uuid")
    private String uuid;

    @ApiModelProperty(value = "商家ID")
    private String userId;

    @ApiModelProperty(value = "页数")
    private Integer page;
    @ApiModelProperty(value = "一页默认条数")
    private Integer limit;
    @ApiModelProperty(value = "用户名")
    private String username;
    @ApiModelProperty(value = "电话号码")
    private String mobile;

}
