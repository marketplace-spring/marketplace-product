package com.marketplace.product.service;

import com.marketplace.product.entity.Image;
import com.marketplace.product.helper.ImageScaler;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URI;
import java.util.UUID;

@Service
public class ImageUploadService {

    public record Uploaded(String root, String large, String medium, String small) {}
    private static final int LARGE_WIDTH = 1024;
    private static final int MEDIUM_WIDTH = 512;
    private static final int SMALL_WIDTH = 256;
    private static final String FOLDER = "/images";
    private static final String OUTPUT_FORMAT = "jpeg";
    private static final String OUTPUT_CONTENT_TYPE = "image/jpeg";

    private final AwsS3StorageService awsS3StorageService;

    ImageUploadService(
            AwsS3StorageService awsS3StorageService
    ) {
        this.awsS3StorageService = awsS3StorageService;
    }

    public Uploaded uploadMultiSize(MultipartFile file) {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("Cannot upload empty file.");
        }

        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            throw new IllegalArgumentException("Invalid file type. Only image files are allowed.");
        }

        String originalFilename = file.getOriginalFilename();
        String fileExtension = originalFilename != null && originalFilename.contains(".") ?
                originalFilename.substring(originalFilename.lastIndexOf(".") + 1) : "jpeg";

        String fileName = FOLDER + "/" + UUID.randomUUID();

        try {

            BufferedImage largeImage = ImageScaler.scaleImage(file.getInputStream(), LARGE_WIDTH, OUTPUT_FORMAT);
            URI largeInfo = awsS3StorageService.putObject(
                    ImageScaler.toByteArrayInputStream(largeImage, fileExtension),
                    OUTPUT_CONTENT_TYPE,
                    fileName+"_" + LARGE_WIDTH + "." + OUTPUT_FORMAT
            );

            BufferedImage mediumImage = ImageScaler.scaleImage(file.getInputStream(), MEDIUM_WIDTH, OUTPUT_FORMAT);
            URI mediumInfo = awsS3StorageService.putObject(
                    ImageScaler.toByteArrayInputStream(mediumImage, fileExtension),
                    OUTPUT_CONTENT_TYPE,
                    fileName+"_" + MEDIUM_WIDTH + "." + OUTPUT_FORMAT
            );

            BufferedImage smallImage = ImageScaler.scaleImage(file.getInputStream(), SMALL_WIDTH, OUTPUT_FORMAT);
            URI smallInfo = awsS3StorageService.putObject(
                    ImageScaler.toByteArrayInputStream(smallImage, fileExtension),
                    OUTPUT_CONTENT_TYPE,
                    fileName+"_" + SMALL_WIDTH + "." + OUTPUT_FORMAT
            );

            return new Uploaded(largeInfo.getScheme() + "://" +largeInfo.getAuthority(),
                    largeInfo.getPath(), mediumInfo.getPath(), smallInfo.getPath());

        } catch (IOException e) {
            throw new RuntimeException("Error processing or uploading image: " + e.getMessage(), e);
        }
    }
}
