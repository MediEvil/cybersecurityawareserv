package com.linkelee.biz.mapper.cvas;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.linkelee.api.model.cvas.ServerType;
import com.linkelee.api.model.cvas.Warningnfo;
import com.linkelee.api.response.cvas.GetBjbgExcelResponse;
import com.linkelee.api.response.cvas.GetBjbgResponse;

import java.util.Date;
import java.util.List;

/**
 * @ClassName: BjbgMapper
 * @Description: TODO
 * @Author: LY
 * @Date: 2021/11/15 14:17
 * @Version: v1.0
 */
@Deprecated
public interface GetServerMapper extends BaseMapper<ServerType> {

    List<ServerType> getServer();

}
