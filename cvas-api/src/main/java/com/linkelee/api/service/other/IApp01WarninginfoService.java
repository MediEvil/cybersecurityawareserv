package com.linkelee.api.service.other;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.linkelee.api.model.other.App01Warninginfo;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author rjt
 * @since 2023-07-24
 */
public interface IApp01WarninginfoService extends IService<App01Warninginfo> {

    IPage<App01Warninginfo> getWarninginfoList(Integer threatLevel, Integer month, int pageNum, int pageSize);

}
