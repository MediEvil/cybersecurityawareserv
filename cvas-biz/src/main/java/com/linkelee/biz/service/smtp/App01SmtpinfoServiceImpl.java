package com.linkelee.biz.service.smtp;

import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.model.ftp.App01Ftpinfo;
import com.linkelee.api.model.smtp.App01Smtpinfo;
import com.linkelee.api.response.ztts.GetBarChartDataResponse;
import com.linkelee.biz.mapper.smtp.App01SmtpinfoMapper;
import com.linkelee.api.service.smtp.IApp01SmtpinfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author rjt
 * @since 2023-07-24
 */
@Service
@DataSource("slave2")
public class App01SmtpinfoServiceImpl extends ServiceImpl<App01SmtpinfoMapper, App01Smtpinfo> implements IApp01SmtpinfoService {


    @Override
    public List<App01Smtpinfo> getSmtpList() {
        QueryWrapper<App01Ftpinfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.gt("sniff_time", DateUtil.offsetHour(DateUtil.date(), -1));
        queryWrapper.isNotNull("dst_latitude");
        queryWrapper.isNotNull("dst_longitude");
        queryWrapper.isNotNull("threat");
        return baseMapper.selectList(new QueryWrapper());
    }

    @Override
    public List<GetBarChartDataResponse> getSmtpBarChartData() {

        QueryWrapper<App01Smtpinfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.gt("sniff_time", DateUtil.offsetHour(DateUtil.date(), -1));
        queryWrapper.isNotNull("dst_latitude");
        queryWrapper.isNotNull("dst_longitude");

        List<App01Smtpinfo> resultList = baseMapper.selectList(queryWrapper);

        Map<String, Long> groupedCounts = resultList.stream()
                .collect(Collectors.groupingBy(App01Smtpinfo::getDstCountry, Collectors.counting()));

        return groupedCounts.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(5)
                .map(entry -> new GetBarChartDataResponse(entry.getKey(), entry.getValue().intValue()))
                .collect(Collectors.toList());
    }
}
