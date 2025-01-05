package com.linkelee.api.service.cvas;

import com.baomidou.mybatisplus.extension.service.IService;
import com.linkelee.api.model.sys.SysLog;

import java.util.List;

/**
 * @ClassName: XtglService
 * @Description: TODO
 * @Author: LY
 * @Date: 2021/11/15 11:42
 * @Version: v1.0
 */
public interface XtglService extends IService<SysLog> {

    /**
     * 获取系统信息
     * @return
     */
    List<SysLog> getXtglList();
}
