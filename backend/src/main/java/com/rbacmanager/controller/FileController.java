package com.rbacmanager.controller;

import com.rbacmanager.model.File;
import com.rbacmanager.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

/**
 * 文件控制器
 * 提供文件管理的 RESTful 接口
 */
@RestController
@RequestMapping("/files")
public class FileController {

    @Autowired
    private FileService fileService;

    /**
     * 文件上传
     * @param file 上传的文件
     * @param ownerId 所有者ID
     * @param parentId 父文件夹ID
     * @return 文件信息
     */
    @PostMapping("/upload")
    public ResponseEntity<File> uploadFile(@RequestParam("file") MultipartFile file,
                                           @RequestParam("ownerId") Long ownerId,
                                           @RequestParam(value = "parentId", required = false) Long parentId) {
        try {
            File uploadedFile = fileService.uploadFile(file, ownerId, parentId);
            return ResponseEntity.ok(uploadedFile);
        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * 文件下载
     * @param fileId 文件ID
     * @return 文件流
     */
    @GetMapping("/download/{fileId}")
    public ResponseEntity<byte[]> downloadFile(@PathVariable Long fileId) {
        try {
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            fileService.downloadFile(fileId, outputStream);
            
            // 获取文件名
            File fileEntity = fileService.getFileById(fileId);
            String fileName = fileEntity.getFileName();
            
            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + fileName);
            headers.add(HttpHeaders.CONTENT_TYPE, "application/octet-stream");
            headers.add(HttpHeaders.CONTENT_LENGTH, String.valueOf(outputStream.size()));
            
            return new ResponseEntity<>(outputStream.toByteArray(), headers, HttpStatus.OK);
        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * 删除文件/文件夹
     * @param fileId 文件ID
     * @return 删除结果
     */
    @DeleteMapping("/{fileId}")
    public ResponseEntity<Boolean> deleteFile(@PathVariable Long fileId) {
        boolean result = fileService.deleteFile(fileId);
        return ResponseEntity.ok(result);
    }

    /**
     * 创建文件夹
     * @param folderName 文件夹名称
     * @param ownerId 所有者ID
     * @param parentId 父文件夹ID
     * @return 文件夹信息
     */
    @PostMapping("/folder")
    public ResponseEntity<File> createFolder(@RequestParam("folderName") String folderName,
                                             @RequestParam("ownerId") Long ownerId,
                                             @RequestParam(value = "parentId", required = false) Long parentId) {
        File folder = fileService.createFolder(folderName, ownerId, parentId);
        if (folder != null) {
            return ResponseEntity.ok(folder);
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * 获取文件列表
     * @param ownerId 所有者ID
     * @param parentId 父文件夹ID
     * @return 文件列表
     */
    @GetMapping
    public ResponseEntity<List<File>> getFileList(@RequestParam("ownerId") Long ownerId,
                                                 @RequestParam(value = "parentId", required = false) Long parentId) {
        List<File> files = fileService.getFileList(ownerId, parentId);
        return ResponseEntity.ok(files);
    }

    /**
     * 获取文件夹列表
     * @param ownerId 所有者ID
     * @param parentId 父文件夹ID
     * @return 文件夹列表
     */
    @GetMapping("/folders")
    public ResponseEntity<List<File>> getFolderList(@RequestParam("ownerId") Long ownerId,
                                                   @RequestParam(value = "parentId", required = false) Long parentId) {
        List<File> folders = fileService.getFolderList(ownerId, parentId);
        return ResponseEntity.ok(folders);
    }

    /**
     * 根据文件ID获取文件信息
     * @param fileId 文件ID
     * @return 文件信息
     */
    @GetMapping("/{fileId}")
    public ResponseEntity<File> getFileById(@PathVariable Long fileId) {
        File file = fileService.getFileById(fileId);
        if (file != null) {
            return ResponseEntity.ok(file);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

}