package com.linkelee.biz.service.word;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.request.word.WordTimeRequset;
import com.linkelee.api.response.word.TsbgResponse;
import com.linkelee.api.service.word.TsbgService;
import com.linkelee.biz.mapper.word.TsbgMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("TsbgService")
@DataSource("slave3")
public class TsbgServiceImpl extends ServiceImpl<TsbgMapper, TsbgResponse> implements TsbgService {
    @Override
    public String getCountIpHttp(WordTimeRequset wordTimeRequset) {
        return baseMapper.getCountIpHttp(wordTimeRequset.getStartTime(),wordTimeRequset.getEndTime());
    }

    @Override
    public String getFVEYIpHttp(WordTimeRequset wordTimeRequset) {
        return baseMapper.getFVEYIpHttp(wordTimeRequset.getStartTime(),wordTimeRequset.getEndTime());
    }

    @Override
    public List<TsbgResponse> getCountryHttp(WordTimeRequset wordTimeRequset) {
        return baseMapper.getCountryHttp(wordTimeRequset.getStartTime(),wordTimeRequset.getEndTime());
    }


    @Override
    public String getCountIpDns(WordTimeRequset wordTimeRequset) {
        return baseMapper.getCountIpDns(wordTimeRequset.getStartTime(),wordTimeRequset.getEndTime());
    }

    @Override
    public String getFVEYIpDns(WordTimeRequset wordTimeRequset) {
        return baseMapper.getFVEYIpDns(wordTimeRequset.getStartTime(),wordTimeRequset.getEndTime());
    }

    @Override
    public List<TsbgResponse> getCountryDns(WordTimeRequset wordTimeRequset) {
        return baseMapper.getCountryDns(wordTimeRequset.getStartTime(),wordTimeRequset.getEndTime());
    }


    @Override
    public String getCountIpIcmp(WordTimeRequset wordTimeRequset) {
        return baseMapper.getCountIpIcmp(wordTimeRequset.getStartTime(),wordTimeRequset.getEndTime());
    }

    @Override
    public String getFVEYIpIcmp(WordTimeRequset wordTimeRequset) {
        return baseMapper.getFVEYIpIcmp(wordTimeRequset.getStartTime(),wordTimeRequset.getEndTime());
    }

    @Override
    public List<TsbgResponse> getCountryIcmp(WordTimeRequset wordTimeRequset) {
        return baseMapper.getCountryIcmp(wordTimeRequset.getStartTime(),wordTimeRequset.getEndTime());
    }


    @Override
    public String getCountIpFtp(WordTimeRequset wordTimeRequset) {
        return baseMapper.getCountIpFtp(wordTimeRequset.getStartTime(),wordTimeRequset.getEndTime());
    }

    @Override
    public String getFVEYIpFtp(WordTimeRequset wordTimeRequset) {
        return baseMapper.getFVEYIpFtp(wordTimeRequset.getStartTime(),wordTimeRequset.getEndTime());
    }

    @Override
    public List<TsbgResponse> getCountryFtp(WordTimeRequset wordTimeRequset) {
        return baseMapper.getCountryFtp(wordTimeRequset.getStartTime(),wordTimeRequset.getEndTime());
    }


    @Override
    public String getCountIpSmtp(WordTimeRequset wordTimeRequset) {
        return baseMapper.getCountIpSmtp(wordTimeRequset.getStartTime(),wordTimeRequset.getEndTime());
    }

    @Override
    public String getFVEYIpSmtp(WordTimeRequset wordTimeRequset) {
        return baseMapper.getFVEYIpSmtp(wordTimeRequset.getStartTime(),wordTimeRequset.getEndTime());
    }

    @Override
    public List<TsbgResponse> getCountrySmtp(WordTimeRequset wordTimeRequset) {
        return baseMapper.getCountrySmtp(wordTimeRequset.getStartTime(),wordTimeRequset.getEndTime());
    }

}
