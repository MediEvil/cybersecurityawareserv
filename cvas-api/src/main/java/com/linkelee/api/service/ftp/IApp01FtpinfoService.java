package com.linkelee.api.service.ftp;

import com.linkelee.api.model.ftp.App01Ftpinfo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.linkelee.api.model.icmp.App01Icmpinfo;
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
public interface IApp01FtpinfoService extends IService<App01Ftpinfo> {
    /**
     * 获取List
     *
     * @return JsonResult
     */
    List<App01Ftpinfo> getFtpList();

    /**
     * 总体态势页面--FTP柱状图数据
     *
     * @return JsonResult
     */
    List<GetBarChartDataResponse> getFtpBarChartData();

}
