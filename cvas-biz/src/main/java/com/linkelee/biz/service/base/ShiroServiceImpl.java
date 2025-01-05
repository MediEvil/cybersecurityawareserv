package com.linkelee.biz.service.base;



import com.linkelee.api.model.sys.SysMenu;
import com.linkelee.api.model.sys.SysUser;
import com.linkelee.api.model.sys.SysUserToken;
import com.linkelee.api.service.base.IShiroService;
import com.linkelee.api.service.sys.ISysRoleService;
import com.linkelee.biz.mapper.sys.SysMenuMapper;
import com.linkelee.biz.mapper.sys.SysUserMapper;
import com.linkelee.biz.mapper.sys.SysUserTokenMapper;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ShiroServiceImpl implements IShiroService {
    @Autowired
    private SysMenuMapper sysMenuMapper;
    @Autowired
    private SysUserMapper sysUserMapper;
    @Autowired
    private SysUserTokenMapper sysUserTokenMapper;
    @Autowired
    private ISysRoleService sysRoleService;

    @Override
    public Set<String> getUserPermissions(long userId) {
        List<String> permsList;
        Long role = sysRoleService.getRoleIdByUserId(userId);
        //系统管理员，拥有最高权限
        if(userId == role){
            List<SysMenu> menuList = sysMenuMapper.selectList(null);
            permsList = new ArrayList<>(menuList.size());
            for(SysMenu menu : menuList){
                permsList.add(menu.getPerms());
            }
        }else{
            permsList = sysUserMapper.queryAllPerms(userId);
        }
        //用户权限列表
        Set<String> permsSet = new HashSet<>();
        for(String perms : permsList){
            if(StringUtils.isBlank(perms)){
                continue;
            }
            permsSet.addAll(Arrays.asList(perms.trim().split(",")));
        }
        return permsSet;
    }

    @Override
    public SysUserToken queryByToken(String token) {
        return sysUserTokenMapper.queryByToken(token);
    }

    @Override
    public SysUser queryUser(Long userId) {
        return sysUserMapper.selectById(userId);
    }
}
