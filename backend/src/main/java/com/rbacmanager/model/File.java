package com.rbacmanager.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.Date;

/**
 * 文件实体类
 * 对应数据库表 sys_file
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class File {

    /**
     * 文件ID
     */
    private Long id;

    /**
     * 文件/文件夹名称
     */
    private String fileName;

    /**
     * 文件/文件夹路径
     */
    private String filePath;

    /**
     * 类型：FILE-文件，FOLDER-文件夹
     */
    private String fileType;

    /**
     * 文件大小（字节），文件夹为0
     */
    private Long fileSize;

    /**
     * 所有者ID
     */
    private Long ownerId;

    /**
     * 父文件夹ID，根目录为NULL
     */
    private Long parentId;

    /**
     * 创建时间
     */
    private Date createTime;

}