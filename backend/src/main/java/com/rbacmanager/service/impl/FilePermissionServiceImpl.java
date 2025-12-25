package com.rbacmanager.service.impl;

import com.rbacmanager.mapper.FilePermissionMapper;
import com.rbacmanager.service.FilePermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 文件权限服务实现类
 */
@Service
public class FilePermissionServiceImpl implements FilePermissionService {

    @Autowired
    private FilePermissionMapper filePermissionMapper;

    @Override
    public boolean hasPermission(Long userId, Long fileId, String permCode) {
        // 检查用户是否拥有文件权限（包括直接权限和角色权限）
        int count = filePermissionMapper.checkFilePermission(userId, fileId, permCode);
        // 如果权限数量大于0，则表示拥有权限
        return count > 0;
    }

}