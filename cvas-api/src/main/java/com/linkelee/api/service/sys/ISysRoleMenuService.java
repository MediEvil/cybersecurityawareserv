package com.linkelee.api.service.sys;

import com.baomidou.mybatisplus.extension.service.IService;
import com.linkelee.api.model.sys.SysRoleMenu;

import java.util.List;


/**
 * 角色与菜单对应关系
 *
 * @author rjt
 */
public interface ISysRoleMenuService extends IService<SysRoleMenu> {
	
	void saveOrUpdate(Long roleId, List<Long> menuIdList);
	
	/**
	 * 根据角色ID，获取菜单ID列表
	 */
	List<Long> queryMenuIdList(Long roleId);

	/**
	 * 根据角色ID数组，批量删除
	 */
	int deleteBatch(Long[] roleIds);



	
}
