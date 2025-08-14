package com.huangyi.fileservice.service;


import com.huangyi.commondomain.domain.R;
import com.huangyi.fileservice.domain.DTO.FileDTO;
import com.huangyi.fileservice.domain.DTO.SignDTO;
import com.huangyi.fileservice.domain.VO.SignVO;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


public interface IFileService {
    FileDTO uploadFile(MultipartFile file);

    SignDTO  getSign();
}
