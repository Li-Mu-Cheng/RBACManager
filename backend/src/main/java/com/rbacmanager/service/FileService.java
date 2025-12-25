package com.rbacmanager.service;

import com.rbacmanager.model.File;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.io.IOException;
import java.io.OutputStream;

/**
 * 文件服务接口
 */
public interface FileService {

    /**
     * 文件上传
     * @param file 上传的文件
     * @param ownerId 所有者ID
     * @param parentId 父文件夹ID
     * @return 文件信息
     * @throws IOException 异常
     */
    File uploadFile(MultipartFile file, Long ownerId, Long parentId) throws IOException;

    /**
     * 文件下载
     * @param fileId 文件ID
     * @param outputStream 输出流
     * @throws IOException 异常
     */
    void downloadFile(Long fileId, OutputStream outputStream) throws IOException;

    /**
     * 删除文件/文件夹
     * @param fileId 文件ID
     * @return 删除结果
     */
    boolean deleteFile(Long fileId);

    /**
     * 创建文件夹
     * @param folderName 文件夹名称
     * @param ownerId 所有者ID
     * @param parentId 父文件夹ID
     * @return 文件夹信息
     */
    File createFolder(String folderName, Long ownerId, Long parentId);

    /**
     * 获取文件列表
     * @param ownerId 所有者ID
     * @param parentId 父文件夹ID
     * @return 文件列表
     */
    List<File> getFileList(Long ownerId, Long parentId);

    /**
     * 获取文件夹列表
     * @param ownerId 所有者ID
     * @param parentId 父文件夹ID
     * @return 文件夹列表
     */
    List<File> getFolderList(Long ownerId, Long parentId);

    /**
     * 根据文件ID获取文件信息
     * @param fileId 文件ID
     * @return 文件信息
     */
    File getFileById(Long fileId);

}