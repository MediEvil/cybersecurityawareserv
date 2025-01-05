package com.linkelee.api.service.icmp;

import com.linkelee.api.model.icmp.App01Icmpinfo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.linkelee.api.model.smtp.App01Smtpinfo;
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
public interface IApp01IcmpinfoService extends IService<App01Icmpinfo> {

    /**
     * 获取List
     *
     * @return JsonResult
     */
    List<App01Icmpinfo> getIcmpList();

    /**
     * 总体态势页面--ICMP柱状图数据
     *
     * @return JsonResult
     */
      List<GetBarChartDataResponse> getICMPBarChartData();
}
