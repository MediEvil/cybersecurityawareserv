package com.linkelee.biz.service.word;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.request.word.WordTimeRequset;
import com.linkelee.api.response.word.WxtskjResponse;
import com.linkelee.api.response.word.WxtsnlResponse;
import com.linkelee.api.service.word.WxtsNlService;
import com.linkelee.biz.mapper.word.WxtsNlMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("WxtsNlService")
@DataSource("slave3")
public class WxtsNlServiceImpl extends ServiceImpl<WxtsNlMapper , WxtsnlResponse> implements WxtsNlService {
    @Override
    public String getcountIpnlHttp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountIpnlHttp(wordTimeRequest);
    }

    @Override
    public String getFVEYIpnlHttp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getFVEYIpnlHttp(wordTimeRequest);
    }

    @Override
    public List<WxtskjResponse> getcountrynlHttp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountrynlHttp(wordTimeRequest);
    }

    @Override
    public String getcountIpnlIcmp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountIpnlIcmp(wordTimeRequest);
    }

    @Override
    public String getFVEYIpnlIcmp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getFVEYIpnlIcmp(wordTimeRequest);
    }

    @Override
    public List<WxtskjResponse> getcountrynlIcmp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountrynlIcmp(wordTimeRequest);
    }

    @Override
    public String getcountIpnlDns(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountIpnlDns(wordTimeRequest);
    }

    @Override
    public String getFVEYIpnlDns(WordTimeRequset wordTimeRequest) {
        return baseMapper.getFVEYIpnlDns(wordTimeRequest);
    }

    @Override
    public List<WxtskjResponse> getcountrynlDns(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountrynlDns(wordTimeRequest);
    }

    @Override
    public String getcountIpnlFtp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountIpnlFtp(wordTimeRequest);
    }

    @Override
    public String getFVEYIpnlFtp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getFVEYIpnlFtp(wordTimeRequest);
    }

    @Override
    public List<WxtskjResponse> getcountrynlFtp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountrynlFtp(wordTimeRequest);
    }

    @Override
    public String getcountIpnlSmtp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountIpnlSmtp(wordTimeRequest);
    }

    @Override
    public String getFVEYIpnlSmtp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getFVEYIpnlSmtp(wordTimeRequest);
    }

    @Override
    public List<WxtskjResponse> getcountrynlSmtp(WordTimeRequset wordTimeRequest) {
        return baseMapper.getcountrynlSmtp(wordTimeRequest);
    }
}
