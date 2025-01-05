package com.linkelee.biz.service.cvas;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.model.sys.SysLog;
import com.linkelee.api.service.cvas.XtglService;
import com.linkelee.biz.mapper.cvas.XtglMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @ClassName: XtglServiceImpl
 * @Description: TODO
 * @Author: LY
 * @Date: 2021/11/15 10:02
 * @Version: v1.0
 */
@Service("XtglService")
public class XtglServiceImpl extends ServiceImpl<XtglMapper, SysLog> implements XtglService {

    @Override
    public List<SysLog> getXtglList() {
        return baseMapper.getXtglList();
    }

}
