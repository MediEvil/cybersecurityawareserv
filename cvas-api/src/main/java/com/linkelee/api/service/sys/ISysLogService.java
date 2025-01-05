package com.linkelee.api.service.sys;

import com.baomidou.mybatisplus.extension.service.IService;
import com.linkelee.api.model.sys.SysLog;
import com.linkelee.api.util.PageUtils;

import java.util.Map;


/**
 * 系统日志
 *
 * @author rjt
 */
public interface ISysLogService extends IService<SysLog> {

    PageUtils queryPage(Map<String, Object> params);

}
