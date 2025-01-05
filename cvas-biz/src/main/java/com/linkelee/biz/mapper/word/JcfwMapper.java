package com.linkelee.biz.mapper.word;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.linkelee.api.response.word.JcfwResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper
public interface JcfwMapper extends BaseMapper<JcfwResponse> {
    List<JcfwResponse> getTitile();

}
