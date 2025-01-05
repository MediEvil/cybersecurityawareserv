
package com.linkelee.server.controller.sys;


import com.linkelee.api.annotation.SysLogSave;
import com.linkelee.api.constant.SysConstants;
import com.linkelee.api.model.base.JsonResult;
import com.linkelee.api.model.sys.SysUser;
import com.linkelee.api.request.sys.PasswordResult;
import com.linkelee.api.service.sys.ISysRoleService;
import com.linkelee.api.service.sys.ISysUserRoleService;
import com.linkelee.api.service.sys.ISysUserService;
import com.linkelee.api.util.PageUtils;
import com.linkelee.api.util.RoleList;
import com.linkelee.api.util.ValidatorUtils;
import com.linkelee.api.validator.AddValidate;
import com.linkelee.api.validator.Assert;
import com.linkelee.api.validator.UpdateValidate;
import com.linkelee.server.controller.base.AbstractController;
import org.apache.commons.lang.ArrayUtils;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.apache.shiro.crypto.hash.Sha256Hash;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 系统用户
 *
 * @author rjt
 */
@RestController
@RequestMapping("/sys/user")
public class SysUserController extends AbstractController {
	@Autowired
	private ISysUserService sysUserService;
	@Autowired
	private ISysUserRoleService sysUserRoleService;
	@Autowired
	private ISysRoleService sysRoleService;


	/**
	 * 所有用户列表
	 */
	@GetMapping("/list")
	@RequiresPermissions("sys:user:list")
	public JsonResult list(@RequestParam Map<String, Object> params){
		Long roleId = getRoleId(getUserId());
		//如果不是超级管理员，则只查询自己创建的角色列表
		if(roleId != RoleList.Role.SUPERSYSUSERID){
		//只有超级管理员，才能查看所有管理员列表
			params.put("createUserId", getUserId());
		}
		PageUtils page = sysUserService.queryPage(params);
		return JsonResult.ok().put("page", page);
	}
	
	/**
	 * 获取登录的用户信息
	 */
	@GetMapping("/info")
	public JsonResult info(){
		return JsonResult.ok().put("user", getUser());
	}
	
	/**
	 * 修改登录用户密码
	 */
	@SysLogSave("修改密码")
	@PostMapping("/password")
	public JsonResult password(@RequestBody PasswordResult result){
		Assert.isBlank(result.getNewPassword(), "新密码不为能空");
		
		//sha256加密
		String password = new Sha256Hash(result.getPassword(), getUser().getSalt()).toHex();
		//sha256加密
		String newPassword = new Sha256Hash(result.getNewPassword(), getUser().getSalt()).toHex();
				
		//更新密码
		boolean flag = sysUserService.updatePassword(getUserId(), password, newPassword);
		if(!flag){
			return JsonResult.error("原密码不正确");
		}
		
		return JsonResult.ok();
	}
	
	/**
	 * 用户信息
	 */
	@GetMapping("/info/{userId}")
	@RequiresPermissions("sys:user:info")
	public JsonResult info(@PathVariable("userId") Long userId){
		SysUser user = sysUserService.getById(userId);
		
		//获取用户所属的角色列表
		List<Long> roleIdList = sysUserRoleService.queryRoleIdList(userId);
		user.setRoleIdList(roleIdList);
		
		return JsonResult.ok().put("user", user);
	}
	
	/**
	 * 保存用户
	 */
	@SysLogSave("保存用户")
	@PostMapping("/save")
	@RequiresPermissions("sys:user:save")
	public JsonResult save(@RequestBody SysUser user){
		ValidatorUtils.validateEntity(user, AddValidate.class);
		
		user.setCreateUserId(getUserId());
		sysUserService.saveUser(user);
		
		return JsonResult.ok();
	}
	
	/**
	 * 修改用户
	 */
	@SysLogSave("修改用户")
	@PostMapping("/update")
	@RequiresPermissions("sys:user:update")
	public JsonResult update(@RequestBody SysUser user){
		ValidatorUtils.validateEntity(user, UpdateValidate.class);

		user.setCreateUserId(getUserId());
		sysUserService.update(user);
		
		return JsonResult.ok();
	}
	
	/**
	 * 删除用户
	 */
	@SysLogSave("删除用户")
	@PostMapping("/delete")
	@RequiresPermissions("sys:user:delete")
	public JsonResult delete(@RequestBody Long[] userIds){
		if(ArrayUtils.contains(userIds, 1L)){
			return JsonResult.error("系统管理员不能删除");
		}
		
		if(ArrayUtils.contains(userIds, getUserId())){
			return JsonResult.error("当前用户不能删除");
		}
		
		sysUserService.deleteBatch(userIds);
		
		return JsonResult.ok();
	}


	private Long getRoleId(Long userId){
		return sysRoleService.getRoleIdByUserId(userId);
	}
}
