package com.linkelee.biz.service.sys;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.model.sys.SysRoleMenu;
import com.linkelee.api.service.sys.ISysRoleMenuService;
import com.linkelee.biz.mapper.sys.SysRoleMenuMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


/**
 * 角色与菜单对应关系
 *
 * @author rjt
 */
@Service("sysRoleMenuService")
public class SysRoleMenuServiceImpl extends ServiceImpl<SysRoleMenuMapper, SysRoleMenu> implements ISysRoleMenuService {

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void saveOrUpdate(Long roleId, List<Long> menuIdList) {
		//先删除角色与菜单关系
		deleteBatch(new Long[]{roleId});

		if(menuIdList.size() == 0){
			return ;
		}

		//保存角色与菜单关系
		for(Long menuId : menuIdList){
			SysRoleMenu SysRoleMenu = new SysRoleMenu();
			SysRoleMenu.setMenuId(menuId);
			SysRoleMenu.setRoleId(roleId);

			this.save(SysRoleMenu);
		}
	}

	@Override
	public List<Long> queryMenuIdList(Long roleId) {
		return baseMapper.queryMenuIdList(roleId);
	}

	@Override
	public int deleteBatch(Long[] roleIds){
		return baseMapper.deleteBatch(roleIds);
	}

}
