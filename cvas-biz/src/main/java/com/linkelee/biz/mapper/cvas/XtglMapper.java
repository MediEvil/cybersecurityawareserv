package com.linkelee.biz.mapper.cvas;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.linkelee.api.model.sys.SysLog;

import java.util.List;

/**
 * @ClassName: XtglMapper
 * @Description: TODO
 * @Author: LY
 * @Date: 2021/11/15 11:53
 * @Version: v1.0
 */
public interface XtglMapper extends BaseMapper<SysLog> {


    List<SysLog> getXtglList();
}
