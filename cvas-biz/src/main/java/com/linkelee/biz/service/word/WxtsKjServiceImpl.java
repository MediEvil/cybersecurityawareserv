package com.linkelee.biz.service.word;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.request.word.WordTimeRequset;
import com.linkelee.api.response.word.WxtskjResponse;
import com.linkelee.api.service.word.WxtsKjService;
import com.linkelee.biz.mapper.word.WxtsKjMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("WxtsKjService")
@DataSource("slave3")
public class WxtsKjServiceImpl extends ServiceImpl<WxtsKjMapper, WxtskjResponse> implements WxtsKjService {
    @Override
    public String getcountIpkjHttp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountIpkjHttp(wordTimeRequest);
    }

    @Override
    public String getFVEYIpkjHttp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getFVEYIpkjHttp(wordTimeRequest);
    }

    @Override
    public List<WxtskjResponse> getcountrykjHttp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountrykjHttp(wordTimeRequest);
    }

    @Override
    public String getcountIpkjIcmp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountIpkjIcmp(wordTimeRequest);
    }

    @Override
    public String getFVEYIpkjIcmp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getFVEYIpkjIcmp(wordTimeRequest);
    }

    @Override
    public List<WxtskjResponse> getcountrykjIcmp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountrykjIcmp(wordTimeRequest);
    }

    @Override
    public String getcountIpkjDns(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountIpkjDns(wordTimeRequest);
    }

    @Override
    public String getFVEYIpkjDns(WordTimeRequset wordTimeRequest) {
        return baseMapper.getFVEYIpkjDns(wordTimeRequest);
    }

    @Override
    public List<WxtskjResponse> getcountrykjDns(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountrykjDns(wordTimeRequest);
    }

    @Override
    public String getcountIpkjFtp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountIpkjFtp(wordTimeRequest);
    }

    @Override
    public String getFVEYIpkjFtp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getFVEYIpkjFtp(wordTimeRequest);
    }

    @Override
    public List<WxtskjResponse> getcountrykjFtp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountrykjFtp(wordTimeRequest);
    }

    @Override
    public String getcountIpkjSmpt(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountIpkjSmpt(wordTimeRequest);
    }

    @Override
    public String getFVEYIpkjSmpt(WordTimeRequset wordTimeRequest) {
        return baseMapper.getFVEYIpkjSmpt(wordTimeRequest);
    }

    @Override
    public List<WxtskjResponse> getcountrykjSmpt(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountrykjSmpt(wordTimeRequest);
    }
}
