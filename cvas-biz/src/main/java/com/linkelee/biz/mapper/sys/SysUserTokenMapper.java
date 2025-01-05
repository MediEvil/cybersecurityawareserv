package com.linkelee.biz.mapper.sys;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.linkelee.api.model.sys.SysUserToken;
import org.apache.ibatis.annotations.Mapper;

/**
 * 系统用户Token
 *
 * @author rjt
 */
@Mapper
public interface SysUserTokenMapper extends BaseMapper<SysUserToken> {

    SysUserToken queryByToken(String token);
	
}
