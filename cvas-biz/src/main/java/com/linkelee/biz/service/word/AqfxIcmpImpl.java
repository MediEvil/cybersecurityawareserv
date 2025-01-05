package com.linkelee.biz.service.word;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.request.word.WordTimeRequset;
import com.linkelee.api.response.word.AqfxIcmpNWCResponse;
import com.linkelee.api.response.word.AqfxIcmpNWResponse;
import com.linkelee.api.response.word.AqfxIcmpThreatResponse;
import com.linkelee.api.response.word.AqfxIcmpWWCResponse;
import com.linkelee.api.service.word.AqfxIcmpService;
import com.linkelee.biz.mapper.word.AqfxImplMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("AqfxIcmpNWService")
@DataSource("slave3")
public class AqfxIcmpImpl extends ServiceImpl<AqfxImplMapper, AqfxIcmpNWResponse> implements AqfxIcmpService {
    @Override
    public List<AqfxIcmpNWResponse> getCountIcmp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getCountIcmp(wordTimeRequest.getStartTime(),wordTimeRequest.getEndTime());
    }

    @Override
    public List<AqfxIcmpNWResponse> getCountIcmpTopOne(WordTimeRequset wordTimeRequest) {
        return baseMapper.getCountIcmpTopOne(wordTimeRequest.getStartTime(),wordTimeRequest.getEndTime());
    }

    @Override
    public String getIcmpWWCount(WordTimeRequset wordTimeRequest) {
        return baseMapper.getIcmpWWCount(wordTimeRequest.getStartTime(),wordTimeRequest.getEndTime());
    }

    @Override
    public List<AqfxIcmpThreatResponse> getThreatType(WordTimeRequset wordTimeRequest) {
        return baseMapper.getThreatType(wordTimeRequest.getStartTime(),wordTimeRequest.getEndTime());
    }

    @Override
    public String getIcmpNWCcount(WordTimeRequset wordTimeRequest) {
        return baseMapper.getIcmpNWCcount(wordTimeRequest.getStartTime(),wordTimeRequest.getEndTime());
    }

    @Override
    public List<AqfxIcmpNWCResponse> getThreatTypeTop(WordTimeRequset wordTimeRequest) {
        return baseMapper.getThreatTypeTop(wordTimeRequest.getStartTime(),wordTimeRequest.getEndTime());
    }

    @Override
    public String getIcmpWWCcount(WordTimeRequset wordTimeRequest) {
        return baseMapper.getIcmpWWCcount(wordTimeRequest.getStartTime(),wordTimeRequest.getEndTime());
    }

    @Override
    public List<AqfxIcmpWWCResponse> getWWCountryTop(WordTimeRequset wordTimeRequest) {
        return baseMapper.getWWCountryTop(wordTimeRequest.getStartTime(),wordTimeRequest.getEndTime());
    }
}
