package com.linkelee.biz.mapper.sys;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.linkelee.api.model.sys.SysCaptcha;
import org.apache.ibatis.annotations.Mapper;

/**
 * 验证码
 *
 * @author rjt
 */
@Mapper
public interface SysCaptchaMapper extends BaseMapper<SysCaptcha> {

}
