package com.linkelee.biz.service.word;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.response.word.JcfwResponse;
import com.linkelee.api.service.word.JcfwService;
import com.linkelee.biz.mapper.word.JcfwMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("JcfwService")
@DataSource("slave3")
public class JcfwServiceImpl extends ServiceImpl<JcfwMapper, JcfwResponse> implements JcfwService {
    @Override
    public List<JcfwResponse> getTitile() {
        return baseMapper.getTitile();
    }
}
