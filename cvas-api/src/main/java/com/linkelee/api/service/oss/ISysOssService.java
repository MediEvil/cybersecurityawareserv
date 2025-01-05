package com.linkelee.api.service.oss;

import com.baomidou.mybatisplus.extension.service.IService;
import com.linkelee.api.model.oss.SysOss;
import com.linkelee.api.util.PageUtils;


import java.util.Map;

/**
 * 文件上传
 *
 * @author rjt
 */
public interface ISysOssService extends IService<SysOss> {

	PageUtils queryPage(Map<String, Object> params);
}
