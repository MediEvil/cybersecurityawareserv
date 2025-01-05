package com.linkelee.biz.service.other;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.model.other.App01Warninginfo;
import com.linkelee.biz.mapper.other.App01WarninginfoMapper;
import com.linkelee.api.service.other.IApp01WarninginfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;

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
public class App01WarninginfoServiceImpl extends ServiceImpl<App01WarninginfoMapper, App01Warninginfo> implements IApp01WarninginfoService {

    @Override
    public IPage<App01Warninginfo> getWarninginfoList(Integer threatLevel, Integer month, int pageNum, int pageSize) {
        QueryWrapper<App01Warninginfo> queryWrapper = new QueryWrapper<>();

        // 添加条件：sniffTime 在传递的月份范围内
        if (month != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(Calendar.MONTH, month - 1); // Calendar中月份是从0开始的，所以要减1
            calendar.set(Calendar.DAY_OF_MONTH, 1);
            calendar.set(Calendar.HOUR_OF_DAY, 0);
            calendar.set(Calendar.MINUTE, 0);
            calendar.set(Calendar.SECOND, 0);

            Date startOfMonth = calendar.getTime();

            calendar.add(Calendar.MONTH, 1);
            calendar.add(Calendar.SECOND, -1); // 设置为上个月的最后一秒
            Date endOfLastMonth = calendar.getTime();

            queryWrapper.between("sniff_time", startOfMonth, endOfLastMonth);
        }


        // 添加条件：threatLevel等于传递的威胁等级
        if (threatLevel != null && threatLevel != 0) {
            queryWrapper.eq("threat_level", threatLevel);
        }
        // 使用Mybatis-plus提供的Page分页对象进行分页查询
        queryWrapper.orderByDesc("sniff_time");
        return baseMapper.selectPage(new Page<>(pageNum, pageSize), queryWrapper);

    }
}
