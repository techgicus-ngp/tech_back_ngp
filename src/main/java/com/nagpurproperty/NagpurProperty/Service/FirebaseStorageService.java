package com.nagpurproperty.NagpurProperty.Service;


import com.google.cloud.storage.Acl;
import com.google.cloud.storage.Blob;
import com.google.firebase.cloud.StorageClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import net.coobird.thumbnailator.Thumbnails;

import com.google.cloud.storage.Bucket;


@Service
public class FirebaseStorageService {

    private static final Logger log = LoggerFactory.getLogger(FirebaseStorageService.class);


    private final Bucket bucket;

    public FirebaseStorageService(Bucket bucket) {
        this.bucket = bucket;
    }

    private static final String FOLDER_PATH = "upload/nagpur-property/files/";

    private static final long MAX_FILE_SIZE = 5 * 1024 * 1024; // 5MB

    private static final List<String> ALLOWED_TYPES = List.of(
            "image/jpeg",
            "image/png",
            "application/pdf"
    );

    public String uploadFile(MultipartFile file) throws IOException {

        log.info("Starting file upload...");

        // Validate file
        validateFile(file);

        // Sanitize and generate unique file name
        String contentType = file.getContentType();
        String originalFileName = StringUtils.cleanPath(file.getOriginalFilename());
        String uniqueFileName = UUID.randomUUID().toString() + "-" + originalFileName;
        String fullPath = FOLDER_PATH + uniqueFileName;

        InputStream uploadStream;

        // ✅ 3. Compress only images
        if (contentType != null && contentType.startsWith("image/")) {

            log.info("Compressing image: {}", originalFileName);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

            Thumbnails.of(file.getInputStream())
                    .size(800, 800)              // resize
                    .keepAspectRatio(true)       // prevent distortion
                    .outputQuality(0.7)          // compression level
                    .toOutputStream(outputStream);

            uploadStream = new ByteArrayInputStream(outputStream.toByteArray());

        }else {
            // PDF or other allowed files
            uploadStream = file.getInputStream();
        }

        // Upload directly from stream — no temp file needed
        Blob blob = bucket.create(
                fullPath,
                uploadStream,
                contentType
        );

        log.info("File uploaded to bucket: {}", fullPath);

        // ❌ Removed public access (important for security)

        // ✅ 5. Generate signed URL (valid for 7 days)
        URL signedUrl = blob.signUrl(7, TimeUnit.DAYS);

        log.info("Generated signed URL");

        return fullPath;

    }

    // ✅ Secure delete
    public void deleteFile(String fileUrl) {
        try {
            if (fileUrl == null || fileUrl.isEmpty()) {
                log.warn("Delete skipped — file URL is null or empty");
                return;
            }

            String baseUrl = "https://storage.googleapis.com/" + bucket.getName() + "/";
            String filePath = fileUrl.replace(baseUrl, "").split("\\?")[0];

            Blob blob = bucket.get(filePath);

            if (blob != null && blob.exists()) {
                blob.delete();
                log.info("File deleted: {}", filePath);
            } else {
                log.warn("File not found: {}", filePath);
            }

        } catch (Exception e) {
            log.error("Error deleting file: {}", fileUrl, e);
        }
    }

    // ✅ File validation method
    private void validateFile(MultipartFile file) {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File is empty or missing");
        }

        if (file.getSize() > MAX_FILE_SIZE) {
            throw new IllegalArgumentException("File size exceeds 5MB limit");
        }

        String contentType = file.getContentType();

        if (contentType == null || !ALLOWED_TYPES.contains(contentType)) {
            throw new IllegalArgumentException("Invalid file type. Only JPG, PNG, PDF allowed");
        }
    }


    // It's generated url of file path for response
    public String generateSignedUrl(String filePath) {
        Blob blob = bucket.get(filePath);

        if (blob == null || !blob.exists()) {
            throw new RuntimeException("File not found");
        }

        URL signedUrl = blob.signUrl(7, TimeUnit.DAYS);
        return signedUrl.toString();
    }

    public String attachSignedUrls(String image) {

        if (image != null) {
            return generateSignedUrl(image);
        }

        return null;
    }
}
