package com.rbacmanager.service.impl;

import com.rbacmanager.mapper.FileMapper;
import com.rbacmanager.model.File;
import com.rbacmanager.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * 文件服务实现类
 */
@Service
public class FileServiceImpl implements FileService {

    @Autowired
    private FileMapper fileMapper;

    /**
     * 文件存储路径
     */
    @Value("${file.upload.dir}")
    private String uploadDir;

    @Override
    public File uploadFile(MultipartFile file, Long ownerId, Long parentId) throws IOException {
        // 确保文件存储目录存在
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // 生成唯一文件名
        String originalFilename = file.getOriginalFilename();
        String fileExtension = StringUtils.getFilenameExtension(originalFilename);
        String fileName = UUID.randomUUID().toString() + "." + fileExtension;

        // 保存文件到本地
        Path filePath = uploadPath.resolve(fileName);
        try (InputStream inputStream = file.getInputStream()) {
            Files.copy(inputStream, filePath);
        }

        // 获取父文件夹路径
        String parentPath = "";
        if (parentId != null) {
            File parentFolder = fileMapper.findById(parentId);
            if (parentFolder != null) {
                parentPath = parentFolder.getFilePath();
            }
        }

        // 构建数据库文件记录
        File fileEntity = new File();
        fileEntity.setFileName(originalFilename);
        fileEntity.setFilePath(filePath.toString());
        fileEntity.setFileType("FILE");
        fileEntity.setFileSize(file.getSize());
        fileEntity.setOwnerId(ownerId);
        fileEntity.setParentId(parentId);
        fileEntity.setCreateTime(new Date());

        // 保存到数据库
        fileMapper.insert(fileEntity);

        return fileEntity;
    }

    @Override
    public void downloadFile(Long fileId, OutputStream outputStream) throws IOException {
        // 根据文件ID查询文件信息
        File fileEntity = fileMapper.findById(fileId);
        if (fileEntity == null || !"FILE".equals(fileEntity.getFileType())) {
            throw new IOException("文件不存在或不是文件类型");
        }

        // 读取文件并写入输出流
        Path filePath = Paths.get(fileEntity.getFilePath());
        Files.copy(filePath, outputStream);
    }

    @Override
    public boolean deleteFile(Long fileId) {
        // 根据文件ID查询文件信息
        File fileEntity = fileMapper.findById(fileId);
        if (fileEntity == null) {
            return false;
        }

        // 删除物理文件或文件夹
        Path filePath = Paths.get(fileEntity.getFilePath());
        try {
            if ("FILE".equals(fileEntity.getFileType())) {
                // 删除文件
                Files.deleteIfExists(filePath);
            } else {
                // 删除文件夹及其内容
                deleteDirectory(filePath);
            }

            // 删除数据库记录
            fileMapper.deleteById(fileId);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public File createFolder(String folderName, Long ownerId, Long parentId) {
        // 生成唯一文件夹名
        String uniqueFolderName = folderName + "_" + UUID.randomUUID().toString().substring(0, 8);

        // 获取父文件夹路径
        String parentPath = uploadDir;
        if (parentId != null) {
            File parentFolder = fileMapper.findById(parentId);
            if (parentFolder != null) {
                parentPath = parentFolder.getFilePath();
            }
        }

        // 构建文件夹路径
        Path folderPath = Paths.get(parentPath, uniqueFolderName);

        try {
            // 创建文件夹
            if (!Files.exists(folderPath)) {
                Files.createDirectories(folderPath);
            }

            // 构建数据库文件夹记录
            File folderEntity = new File();
            folderEntity.setFileName(folderName);
            folderEntity.setFilePath(folderPath.toString());
            folderEntity.setFileType("FOLDER");
            folderEntity.setFileSize(0L);
            folderEntity.setOwnerId(ownerId);
            folderEntity.setParentId(parentId);
            folderEntity.setCreateTime(new Date());

            // 保存到数据库
            fileMapper.insert(folderEntity);

            return folderEntity;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<File> getFileList(Long ownerId, Long parentId) {
        return fileMapper.findFilesByOwnerId(ownerId, parentId);
    }

    @Override
    public List<File> getFolderList(Long ownerId, Long parentId) {
        return fileMapper.findFoldersByOwnerId(ownerId, parentId);
    }

    @Override
    public File getFileById(Long fileId) {
        return fileMapper.findById(fileId);
    }

    /**
     * 递归删除文件夹及其内容
     * @param directory 文件夹路径
     * @throws IOException 异常
     */
    private void deleteDirectory(Path directory) throws IOException {
        if (Files.exists(directory) && Files.isDirectory(directory)) {
            // 递归删除文件夹内的所有文件和子文件夹
            Files.walk(directory)
                    .sorted((path1, path2) -> path2.compareTo(path1)) // 从最深层开始删除
                    .forEach(path -> {
                        try {
                            Files.deleteIfExists(path);
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    });
        }
    }

}