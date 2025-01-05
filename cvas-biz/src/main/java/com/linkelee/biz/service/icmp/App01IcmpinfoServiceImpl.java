package com.linkelee.biz.service.icmp;

import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.model.ftp.App01Ftpinfo;
import com.linkelee.api.model.icmp.App01Icmpinfo;
import com.linkelee.api.response.ztts.GetBarChartDataResponse;
import com.linkelee.biz.mapper.icmp.App01IcmpinfoMapper;
import com.linkelee.api.service.icmp.IApp01IcmpinfoService;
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
public class App01IcmpinfoServiceImpl extends ServiceImpl<App01IcmpinfoMapper, App01Icmpinfo> implements IApp01IcmpinfoService {


    @Override
    public List<App01Icmpinfo> getIcmpList() {
        QueryWrapper<App01Icmpinfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.gt("sniff_time", DateUtil.offsetHour(DateUtil.date(), -1));
        queryWrapper.isNotNull("dst_latitude");
        queryWrapper.isNotNull("dst_longitude");
        queryWrapper.isNotNull("threat");
        return baseMapper.selectList(new QueryWrapper());
    }

    @Override
    public List<GetBarChartDataResponse> getICMPBarChartData() {

        QueryWrapper<App01Icmpinfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.gt("sniff_time", DateUtil.offsetHour(DateUtil.date(), -1));
        queryWrapper.isNotNull("dst_latitude");
        queryWrapper.isNotNull("dst_longitude");

        List<App01Icmpinfo> resultList = baseMapper.selectList(queryWrapper);

        Map<String, Long> groupedCounts = resultList.stream()
                .collect(Collectors.groupingBy(App01Icmpinfo::getDstCountry, Collectors.counting()));

        return groupedCounts.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(5)
                .map(entry -> new GetBarChartDataResponse(entry.getKey(), entry.getValue().intValue()))
                .collect(Collectors.toList());
    }

}
