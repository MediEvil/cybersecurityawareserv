package com.linkelee.api.service.sys;

import com.baomidou.mybatisplus.extension.service.IService;
import com.linkelee.api.model.sys.SysUserRole;


import java.util.List;


/**
 * 用户与角色对应关系
 *
 * @author rjt
 */
public interface ISysUserRoleService extends IService<SysUserRole> {
	
	void saveOrUpdate(Long userId, List<Long> roleIdList);
	
	/**
	 * 根据用户ID，获取角色ID列表
	 */
	List<Long> queryRoleIdList(Long userId);

	/**
	 * 根据角色ID数组，批量删除
	 */
	int deleteBatch(Long[] roleIds);

	/**
	 *根据user_id查询角色权限
	 */
	SysUserRole queryRoleByUserId(Long currUserId);
}
