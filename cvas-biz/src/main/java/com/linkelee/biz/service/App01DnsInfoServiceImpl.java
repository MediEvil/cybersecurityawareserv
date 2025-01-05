package com.linkelee.biz.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.model.App01DnsInfo;
import com.linkelee.api.service.IApp01DnsInfoService;
import com.linkelee.biz.mapper.App01DnsInfoMapper;
import org.springframework.stereotype.Service;

@DataSource("slave2")
@Service("app01DnsInfoService")
public class App01DnsInfoServiceImpl extends ServiceImpl<App01DnsInfoMapper, App01DnsInfo> implements IApp01DnsInfoService {
}
