package com.example.demo.service;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.ObjectMetadata;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@Service
public class R2StorageService {
//  private final AmazonS3 s3;
//  public R2StorageService(AmazonS3 s3){
//    this.s3 = s3;
//  }
//
//  @Value("${r2.bucket}")
//  String bucket;
//
//  @Value("${app.publicBaseUrl:}")
//  String publicBase;
//
//  public String upload(MultipartFile file, String prefix) throws IOException {
//    String key = (prefix==null? "" : prefix + "/") + UUID.randomUUID() + "-" + file.getOriginalFilename();
//    ObjectMetadata md = new ObjectMetadata();
//    md.setContentType(file.getContentType());
//    md.setContentLength(file.getSize());
//    s3.putObject(bucket, key, file.getInputStream(), md);
//    if(publicBase != null && !publicBase.isEmpty()) return publicBase + "/" + key;
//    return s3.getUrl(bucket, key).toString();
//  }
}
