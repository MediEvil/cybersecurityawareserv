package com.linkelee.biz.service.word;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.request.word.WordTimeRequset;
import com.linkelee.api.response.word.AqfxDnsNWResponse;
import com.linkelee.api.response.word.AqfxDnsResponse;
import com.linkelee.api.response.word.AqfxDnsWWResponse;
import com.linkelee.api.service.word.AqfxDnsService;
import com.linkelee.biz.mapper.word.AqfxDnsMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("AqfxDnsService")
@DataSource("slave3")
public class AqfxDnsServiceImpl extends ServiceImpl<AqfxDnsMapper, AqfxDnsResponse> implements AqfxDnsService {
    @Override
    public String getDnsIpCount(WordTimeRequset wordTimeRequest) {
        return baseMapper.getDnsIpCount(wordTimeRequest.getStartTime(),wordTimeRequest.getEndTime());
    }

    @Override
    public String getDnsIpFVEYCount(WordTimeRequset wordTimeRequest) {
        return baseMapper.getDnsIpFVEYCount(wordTimeRequest.getStartTime(),wordTimeRequest.getEndTime());
    }

    @Override
    public List<AqfxDnsResponse> getCountryTop(WordTimeRequset wordTimeRequest) {
        return baseMapper.getCountryTop(wordTimeRequest.getStartTime(),wordTimeRequest.getEndTime());
    }

    @Override
    public List<AqfxDnsNWResponse> getDnsIpTop(WordTimeRequset wordTimeRequest) {
        return baseMapper.getDnsIpTop(wordTimeRequest.getStartTime(),wordTimeRequest.getEndTime());
    }

    @Override
    public List<AqfxDnsNWResponse> getDnsbytesTop(WordTimeRequset wordTimeRequest) {
        return baseMapper.getDnsbytesTop(wordTimeRequest.getStartTime(),wordTimeRequest.getEndTime());
    }

    @Override
    public String getDnsWNIpCount(WordTimeRequset wordTimeRequest) {
        return baseMapper.getDnsWNIpCount(wordTimeRequest.getStartTime(),wordTimeRequest.getEndTime());
    }

    @Override
    public List<AqfxDnsWWResponse> getDnsWWIpTop(WordTimeRequset wordTimeRequest) {
        return baseMapper.getDnsWWIpTop(wordTimeRequest.getStartTime(),wordTimeRequest.getEndTime());
    }

    @Override
    public List<AqfxDnsWWResponse> getDnsWWIBytespTop(WordTimeRequset wordTimeRequest) {
        return baseMapper.getDnsWWIBytespTop(wordTimeRequest.getStartTime(),wordTimeRequest.getEndTime());
    }
}
