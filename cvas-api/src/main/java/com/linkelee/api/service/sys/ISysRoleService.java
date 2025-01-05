package com.linkelee.api.service.sys;

import com.baomidou.mybatisplus.extension.service.IService;
import com.linkelee.api.model.sys.SysRole;
import com.linkelee.api.util.PageUtils;


import java.util.List;
import java.util.Map;


/**
 * 角色
 *
 * @author rjt
 */
public interface ISysRoleService extends IService<SysRole> {

	PageUtils queryPage(Map<String, Object> params);

	void saveRole(SysRole role);

	void update(SysRole role);

	void deleteBatch(Long[] roleIds);

	
	/**
	 * 查询用户创建的角色ID列表
	 */
	List<Long> queryRoleIdList(Long createUserId);

	Long getRoleIdByUserId(Long userId);

}
