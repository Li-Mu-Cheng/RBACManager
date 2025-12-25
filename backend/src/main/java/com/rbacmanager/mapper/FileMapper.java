package com.rbacmanager.mapper;

import com.rbacmanager.model.File;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 文件数据访问接口
 */
@Mapper
public interface FileMapper {

    /**
     * 根据文件ID查询文件
     * @param id 文件ID
     * @return 文件信息
     */
    File findById(@Param("id") Long id);

    /**
     * 查询用户的所有文件（支持按父文件夹ID筛选）
     * @param ownerId 所有者ID
     * @param parentId 父文件夹ID
     * @return 文件列表
     */
    List<File> findFilesByOwnerId(@Param("ownerId") Long ownerId, @Param("parentId") Long parentId);

    /**
     * 查询用户的所有文件夹
     * @param ownerId 所有者ID
     * @param parentId 父文件夹ID
     * @return 文件夹列表
     */
    List<File> findFoldersByOwnerId(@Param("ownerId") Long ownerId, @Param("parentId") Long parentId);

    /**
     * 插入文件/文件夹
     * @param file 文件信息
     * @return 插入结果
     */
    int insert(File file);

    /**
     * 更新文件/文件夹
     * @param file 文件信息
     * @return 更新结果
     */
    int update(File file);

    /**
     * 删除文件/文件夹
     * @param id 文件ID
     * @return 删除结果
     */
    int deleteById(@Param("id") Long id);

    /**
     * 统计文件数量
     * @param ownerId 所有者ID
     * @param parentId 父文件夹ID
     * @return 文件数量
     */
    int countFiles(@Param("ownerId") Long ownerId, @Param("parentId") Long parentId);

}