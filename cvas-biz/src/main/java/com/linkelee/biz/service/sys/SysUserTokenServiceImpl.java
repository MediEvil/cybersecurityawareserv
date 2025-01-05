package com.linkelee.biz.service.sys;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.model.base.JsonResult;
import com.linkelee.api.model.sys.SysUserToken;
import com.linkelee.api.service.sys.ISysUserTokenService;
import com.linkelee.api.util.DateUtils;
import com.linkelee.biz.mapper.sys.SysUserTokenMapper;
import com.linkelee.biz.oauth2.TokenGenerator;
import org.springframework.stereotype.Service;

import java.util.Date;


@Service("sysUserTokenService")
public class SysUserTokenServiceImpl extends ServiceImpl<SysUserTokenMapper, SysUserToken> implements ISysUserTokenService {
	//PC token 30天后过期
	private final static int EXPIRE = 3600 * 720;

	//APP token 30天后过期
	private final static int APPEXPIRE = 3600 * 720;

	@Override
	public JsonResult createToken(long userId , String  type) {
		//生成一个token
		String token = TokenGenerator.generateValue();

		//当前时间
		Date now = new Date();
		Date expireTime =new Date();
		//过期时间
		//pc
		if("1".equals(type)){
			expireTime= new Date(DateUtils.addDateSeconds(now,EXPIRE).getTime());
		}
		//app
		if("2".equals(type)){
			 expireTime = new Date(DateUtils.addDateSeconds(now,APPEXPIRE).getTime());
		}
		//判断是否生成过token
		SysUserToken tokenEntity = this.getById(userId);
		if(tokenEntity == null){
			tokenEntity = new SysUserToken();
			tokenEntity.setUserId(userId);
			tokenEntity.setToken(token);
			tokenEntity.setUpdateTime(now);
			tokenEntity.setExpireTime(expireTime);

			//保存token
			this.save(tokenEntity);
		}else{
			tokenEntity.setToken(token);
			tokenEntity.setUpdateTime(now);
			tokenEntity.setExpireTime(expireTime);

			//更新token
			this.updateById(tokenEntity);
		}

		JsonResult result = JsonResult.ok().put("token", token).put("expire", EXPIRE);

		return result;
	}

	@Override
	public void logout(long userId) {
		//生成一个token
		String token = TokenGenerator.generateValue();

		//修改token
		SysUserToken tokenEntity = new SysUserToken();
		tokenEntity.setUserId(userId);
		tokenEntity.setToken(token);
		this.updateById(tokenEntity);
	}
}
