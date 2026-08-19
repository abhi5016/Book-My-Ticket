package com.jsp.book.controller;

import com.jsp.book.service.CloudinaryService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/image")
public class ImageController {

    private final CloudinaryService cloudinaryService;

    public ImageController(
            CloudinaryService cloudinaryService
    ) {
        this.cloudinaryService = cloudinaryService;
    }

    @PostMapping("/upload")
    public String uploadImage(
            @RequestParam("file")
            MultipartFile file
    ) {

        return cloudinaryService
                .uploadImage(file);
    }
}