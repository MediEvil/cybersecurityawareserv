package com.linkelee.api.service.smtp;

import com.linkelee.api.model.smtp.App01Smtpinfo;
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
public interface IApp01SmtpinfoService extends IService<App01Smtpinfo> {

    /**
     * 获取List
     *
     * @return JsonResult
     */
    List<App01Smtpinfo> getSmtpList();

    /**
     * 总体态势页面--FTP柱状图数据
     *
     * @return JsonResult
     */
    List<GetBarChartDataResponse> getSmtpBarChartData();
}
