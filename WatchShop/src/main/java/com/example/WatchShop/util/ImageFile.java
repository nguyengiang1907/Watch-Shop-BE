package com.example.WatchShop.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Date;
import java.util.UUID;

@Slf4j
public final class ImageFile {
    // 1. Sử dụng "/" thay vì "\\" để tương thích mọi hệ điều hành (Windows/Linux)
    public static final String PATH_IMAGE = System.getProperty("user.dir") + "/uploads/image/";

    // Lưu ý: URL này nên khớp với config trong StaticResourceConfig (Handler là /api/image/**)
    public static final String URL_API_IMAGE = "http://localhost:8080/api/image/";

    private ImageFile() {
    }

    public static String saveImageFile(MultipartFile imageFile) throws IOException {
        if (imageFile == null || imageFile.isEmpty()) {
            return "";
        }

        // 2. Cực kỳ quan trọng: Kiểm tra và tạo thư mục nếu chưa tồn tại
        // Nếu không có dòng này, Files.copy sẽ báo lỗi "NoSuchFileException"
        Path path = Paths.get(PATH_IMAGE);
        if (!Files.exists(path)) {
            Files.createDirectories(path);
        }

        String extension = getFileExtension(imageFile);
        String filename = randomFileName(extension);

        // 3. Sử dụng try-with-resources để tự động đóng InputStream (Tránh rò rỉ bộ nhớ)
        try (InputStream inputStream = imageFile.getInputStream()) {
            Path filePath = path.resolve(filename);
            Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);

            log.info("Lưu file thành công tại: " + filePath.toAbsolutePath());
            return filename;
        } catch (IOException e) {
            log.error("Lỗi khi lưu file: ", e);
            throw e;
        }
    }

    public static String randomFileName(String extension) {
        String randomUUID = UUID
                .randomUUID()
                .toString()
                .replace("-", "");
        long timeStamp = new Date().getTime();
        return randomUUID + timeStamp + "." + extension;
    }

    private static String getFileExtension(MultipartFile file) {
        String originalFileName = file.getOriginalFilename();
        if (originalFileName == null || !originalFileName.contains(".")) {
            return "jpg"; // Trả về mặc định nếu không lấy được đuôi file
        }
        return originalFileName.substring(originalFileName.lastIndexOf(".") + 1);
    }

    public static boolean deleteImageFile(String imageName) {
        if (imageName == null || imageName.isEmpty()) return false;

        Path path = Paths.get(PATH_IMAGE).resolve(imageName);
        try {
            return Files.deleteIfExists(path); // Dùng deleteIfExists an toàn hơn
        } catch (IOException e) {
            log.error("Lỗi khi xóa file: " + imageName, e);
            return false;
        }
    }
}