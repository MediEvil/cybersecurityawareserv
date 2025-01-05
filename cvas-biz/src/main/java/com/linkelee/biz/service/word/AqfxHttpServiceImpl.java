package com.linkelee.biz.service.word;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.request.word.WordTimeRequset;
import com.linkelee.api.response.word.AqfxHttpResponse;
import com.linkelee.api.service.word.AqfxHttpService;
import com.linkelee.biz.mapper.word.AqfxHttpMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("AqfxHttpService")
@DataSource("slave3")
public class AqfxHttpServiceImpl extends ServiceImpl<AqfxHttpMapper, AqfxHttpResponse> implements AqfxHttpService {
    @Override
    public String getcountIpAqfxHttp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountIpAqfxHttp(wordTimeRequest.getStartTime(),wordTimeRequest.getEndTime());
    }

    @Override
    public List<AqfxHttpResponse> getcountryAqfxHttp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountryAqfxHttp(wordTimeRequest.getStartTime(),wordTimeRequest.getEndTime());
    }

    @Override
    public String gettopThreatHttp(WordTimeRequset wordTimeRequest) {
        return baseMapper.gettopThreatHttp(wordTimeRequest.getStartTime(),wordTimeRequest.getEndTime());
    }

    @Override
    public List<AqfxHttpResponse> getcountryAqfxHttpTopOne(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountryAqfxHttpTopOne(wordTimeRequest.getThreatType(),wordTimeRequest.getStartTime(),wordTimeRequest.getEndTime());
    }

    @Override
    public List<AqfxHttpResponse> getcountryAqfxHttpCCTop(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountryAqfxHttpCCTop(wordTimeRequest.getStartTime(),wordTimeRequest.getEndTime());
    }

    @Override
    public List<AqfxHttpResponse> getcountryAqfxHttpDYTop(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountryAqfxHttpDYTop(wordTimeRequest.getStartTime(),wordTimeRequest.getEndTime());
    }
}
