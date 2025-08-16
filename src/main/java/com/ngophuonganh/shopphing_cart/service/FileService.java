package com.ngophuonganh.shopphing_cart.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileService {
    public Boolean uploadFileS3(MultipartFile file, Integer bucketType);
}
