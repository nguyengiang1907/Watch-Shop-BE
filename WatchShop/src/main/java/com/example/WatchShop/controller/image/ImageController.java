package com.example.WatchShop.controller.image;

import com.example.WatchShop.util.ImageFile;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;

@RestController
@RequestMapping("api/image")
@Slf4j
public class ImageController {

    // ✅ Giữ nguyên endpoint cũ
    @GetMapping("/{imageName}")
    public ResponseEntity<?> getImage(@PathVariable("imageName") String imageName) {
        if (imageName == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        Path fileName = Paths.get(ImageFile.PATH_IMAGE, imageName);
        try {
            byte[] buffer = Files.readAllBytes(fileName);
            ByteArrayResource bytes = new ByteArrayResource(buffer);
            return ResponseEntity
                    .ok()
                    .contentLength(buffer.length)
                    .contentType(MediaType.IMAGE_PNG)
                    .body(bytes);
        } catch (IOException e) {
            if ("undefined".equals(imageName)) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
            }
            return ResponseEntity.status(HttpStatus.OK).build();
        }
    }

    // ✅ Thêm endpoint upload
    @PostMapping("/upload")
    public ResponseEntity<?> uploadImage(@RequestParam("file") MultipartFile file) {
        try {
            String filename = ImageFile.saveImageFile(file);
            if (filename.isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("message", "File rỗng"));
            }
            String url = ImageFile.URL_API_IMAGE + filename;
            return ResponseEntity.ok(Map.of(
                    "filename", filename,
                    "url", url
            ));
        } catch (IOException e) {
            log.error("Upload thất bại", e);
            return ResponseEntity.internalServerError()
                    .body(Map.of("message", "Upload thất bại: " + e.getMessage()));
        }
    }

    // ✅ Thêm endpoint xóa ảnh (optional)
    @DeleteMapping("/{imageName}")
    public ResponseEntity<?> deleteImage(@PathVariable String imageName) {
        boolean deleted = ImageFile.deleteImageFile(imageName);
        if (deleted) {
            return ResponseEntity.ok(Map.of("message", "Xóa thành công"));
        }
        return ResponseEntity.badRequest().body(Map.of("message", "Xóa thất bại hoặc file không tồn tại"));
    }
}