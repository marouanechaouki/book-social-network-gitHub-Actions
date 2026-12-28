package fr.cnam.booknetwork.file;


import jakarta.annotation.Nonnull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static java.io.File.separator;
import static java.lang.System.currentTimeMillis;


@Service
@RequiredArgsConstructor
@Slf4j
public class FileStorageService {
    @Value("${application.file.upload.photos-output-path}")
    private String fileUploadPath;

    public String saveFile(@Nonnull MultipartFile sourceFile,
                           @Nonnull Integer userId) {
        final String fileUploadSubPath = "users" + separator + "books" + userId;
        return uploadFile(sourceFile, fileUploadSubPath);
    }

    private String uploadFile(@Nonnull MultipartFile sourceFile,@Nonnull String fileUploadSubPath) {
        final String  finalUploadPath = fileUploadPath + separator +  fileUploadSubPath;
        File targetFolder = new File(finalUploadPath);
        if (!targetFolder.exists()) {
            boolean folderCreated = targetFolder.mkdirs();
            if (folderCreated) {
                log.warn("Fail to create the target folder {}", finalUploadPath);
                return null;
            }
            final String fileExtension = getFileExtension(sourceFile.getOriginalFilename());
            // .uploads/users/1/23232323.jpg <----- final name of the file
            String targetFilePath = finalUploadPath + separator + currentTimeMillis() + "." + fileExtension;
            Path targetPath = Paths.get(targetFilePath);
            try {
                Files.write(targetPath, sourceFile.getBytes());
                log.info(String.format("Successfully saved file %s", targetFilePath));
                return targetFilePath;
            } catch (IOException e) {
                log.error("File was not saved", e);
            }

        }
        return null;
    }

    private String getFileExtension(@Nullable String fileName) {
        if (fileName == null || fileName.length() == 0) {
            return "";
        }
        // something.jpg
        int lastDotIndex = fileName.lastIndexOf('.');
        if (lastDotIndex == -1) {
            return "";
        }
        return fileName.substring(lastDotIndex + 1).toLowerCase();
    }
}

