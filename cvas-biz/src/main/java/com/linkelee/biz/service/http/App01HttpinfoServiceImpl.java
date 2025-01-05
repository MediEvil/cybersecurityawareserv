package com.linkelee.biz.service.http;

import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.model.http.App01Httpinfo;
import com.linkelee.api.model.icmp.App01Icmpinfo;
import com.linkelee.api.response.ztts.GetBarChartDataResponse;
import com.linkelee.biz.mapper.http.App01HttpinfoMapper;
import com.linkelee.api.service.http.IApp01HttpinfoService;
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
public class App01HttpinfoServiceImpl extends ServiceImpl<App01HttpinfoMapper, App01Httpinfo> implements IApp01HttpinfoService {

    @Override
    public List<App01Httpinfo> getHttpList() {
        QueryWrapper<App01Httpinfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.gt("sniff_time", DateUtil.offsetHour(DateUtil.date(), -1));
        queryWrapper.isNotNull("dst_latitude");
        queryWrapper.isNotNull("dst_longitude");
        queryWrapper.isNotNull("threat");
        return baseMapper.selectList(new QueryWrapper());
    }

    @Override
    public List<GetBarChartDataResponse> getHttpBarChartData() {
        QueryWrapper<App01Httpinfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.gt("sniff_time", DateUtil.offsetHour(DateUtil.date(), -1));
        queryWrapper.isNotNull("dst_latitude");
        queryWrapper.isNotNull("dst_longitude");

        List<App01Httpinfo> resultList = baseMapper.selectList(queryWrapper);

        Map<String, Long> groupedCounts = resultList.stream()
                .collect(Collectors.groupingBy(App01Httpinfo::getDstCountry, Collectors.counting()));

        return groupedCounts.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(5)
                .map(entry -> new GetBarChartDataResponse(entry.getKey(), entry.getValue().intValue()))
                .collect(Collectors.toList());
    }
}
