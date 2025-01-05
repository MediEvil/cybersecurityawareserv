package com.linkelee.api.service.http;

import com.linkelee.api.model.ftp.App01Ftpinfo;
import com.linkelee.api.model.http.App01Httpinfo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.linkelee.api.response.ztts.GetBarChartDataResponse;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author rjt
 * @since 2023-07-24
 */
public interface IApp01HttpinfoService extends IService<App01Httpinfo> {

    /**
     * 获取List
     *
     * @return JsonResult
     */
    List<App01Httpinfo> getHttpList();

    /**
     * 总体态势页面--HTTP柱状图数据
     *
     * @return JsonResult
     */
    List<GetBarChartDataResponse> getHttpBarChartData();
}
