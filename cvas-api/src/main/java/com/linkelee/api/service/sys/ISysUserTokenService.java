package com.linkelee.api.service.sys;

import com.baomidou.mybatisplus.extension.service.IService;
import com.linkelee.api.model.base.JsonResult;
import com.linkelee.api.model.sys.SysUserToken;


/**
 * 用户Token
 *
 * @author rjt
 */
public interface ISysUserTokenService extends IService<SysUserToken> {

	/**
	 * 生成token
	 * @param userId  用户ID  , type （1:pc 2 app）
	 */
	JsonResult createToken(long userId,String type);

	/**
	 * 退出，修改token值
	 * @param userId  用户ID
	 */
	void logout(long userId);

}
