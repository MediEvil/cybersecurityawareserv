package com.linkelee.api.service.dns;

import com.linkelee.api.model.dns.App01Dnsinfo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.linkelee.api.model.ftp.App01Ftpinfo;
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
public interface IApp01DnsinfoService extends IService<App01Dnsinfo> {


    /**
     * 获取List
     *
     * @return JsonResult
     */
    List<App01Dnsinfo> getDnsList();

    /**
     * 总体态势页面--DNS柱状图数据
     *
     * @return JsonResult
     */
    List<GetBarChartDataResponse> getDnsBarChartData();

}
