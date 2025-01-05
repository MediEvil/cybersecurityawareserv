package com.linkelee.api.service.base;



import com.linkelee.api.model.sys.SysUser;
import com.linkelee.api.model.sys.SysUserToken;

import java.util.Set;

/**
 * shiro相关接口
 *
 * @author rjt
 */
public interface IShiroService {
    /**
     * 获取用户权限列表
     */
    Set<String> getUserPermissions(long userId);

    SysUserToken queryByToken(String token);

    /**
     * 根据用户ID，查询用户
     * @param userId
     */
    SysUser queryUser(Long userId);
}
