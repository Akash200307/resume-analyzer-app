package com.kenchin.resume_analyzer.resume_analyzer.service;

import java.io.IOException;


import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class resumeService {
     private final Tika tika = new Tika();

     public String extractString(MultipartFile file) throws TikaException,IOException{
        return tika.parseToString(file.getInputStream());
     }

}
