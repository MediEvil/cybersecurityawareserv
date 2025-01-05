package com.linkelee.server.controller.sys;


import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.annotation.SysLogSave;
import com.linkelee.api.model.base.JsonResult;
import com.linkelee.api.model.sys.SysLog;
import com.linkelee.api.model.sys.SysUser;
import com.linkelee.api.model.sys.SysUserRole;
import com.linkelee.api.request.sys.SysLoginRequest;
import com.linkelee.api.service.sys.*;
import com.linkelee.api.util.HttpContextUtils;
import com.linkelee.api.util.IPUtils;
import com.linkelee.server.controller.base.AbstractController;
import lombok.extern.java.Log;
import org.apache.commons.io.IOUtils;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.crypto.hash.Sha256Hash;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.imageio.ImageIO;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Date;
import java.util.Map;

/**
 * 登录相关
 *
 * @author rjt
 */
@RestController
public class SysLoginController extends AbstractController {
	@Autowired
	private ISysUserService sysUserService;
	@Autowired
	private ISysUserTokenService sysUserTokenService;
	@Autowired
	private ISysCaptchaService sysCaptchaService;
	@Autowired
	private ISysUserRoleService iSysUserRoleService;
	@Autowired
	private ISysLogService sysLogService;

	/**
	 * 验证码
	 */
	@DataSource
	@GetMapping("captcha.jpg")
	public void captcha(HttpServletResponse response, String uuid)throws IOException {
		response.setHeader("Cache-Control", "no-store, no-cache");
		response.setContentType("image/jpeg");

		//获取图片验证码
		BufferedImage image = sysCaptchaService.getCaptcha(uuid);

		ServletOutputStream out = response.getOutputStream();
		//ImageIO.write(image, "jpg", new File("f:\\test.jpg"));
		ImageIO.write(image, "jpg", out);
		IOUtils.closeQuietly(out);
	}

	/**
	 * 登录
	 */
	@PostMapping("/sys/login")
	public Map<String, Object> login(@RequestBody SysLoginRequest request)throws IOException {
		HttpServletRequest requestqe = HttpContextUtils.getHttpServletRequest();
		boolean captcha = sysCaptchaService.validate(request.getUuid(), request.getCaptcha());
		if(!captcha){
			return JsonResult.error("验证码不正确");
		}

		//用户信息
		SysUser user = sysUserService.queryByUserName(request.getUsername());

		//账号不存在、密码错误
		if(user == null || !user.getPassword().equals(new Sha256Hash(request.getPassword(), user.getSalt()).toHex())) {
			return JsonResult.error("账号或密码不正确");
		}

		//账号锁定
		if(user.getStatus() == 0){
			return JsonResult.error("账号已被锁定,请联系管理员");
		}


		//保存日志信息
		SysLog sysLog = new SysLog();
		sysLog.setOperation("系统登录");
		sysLog.setMethod("login");
		sysLog.setParams("1111");
		long beginTime = System.currentTimeMillis();
		//设置IP地址
		sysLog.setIp(IPUtils.getIpAddr(requestqe));
		sysLog.setUsername(request.getUsername());
		sysLog.setTime(System.currentTimeMillis() - beginTime);
		sysLog.setCreateDate(new Date());
		//保存系统日志
		sysLogService.save(sysLog);

		//生成token，并保存到数据库
		JsonResult r = sysUserTokenService.createToken(user.getUserId(),"1");
		SysUserRole sysUserRole = iSysUserRoleService.queryRoleByUserId(user.getUserId());
		r.put("userId",user.getUserId());
		r.put("roleId",sysUserRole.getRoleId());
		return r;
	}





	/**
	 * 退出
	 */
	@PostMapping("/sys/logout")
	public JsonResult logout() {
		sysUserTokenService.logout(getUserId());
		return JsonResult.ok();
	}
	
}
