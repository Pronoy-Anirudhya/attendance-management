package com.bracits.payrollmybrac.utils.helper;


import com.bracits.payrollmybrac.utils.constant.StorageConstant;
import org.springframework.web.multipart.MultipartFile;


public class StorageUtil {
    private StorageUtil() {}

    public static Boolean isValidAttachment(MultipartFile file) {
        return file != null &&
                !file.isEmpty() &&
                file.getContentType() != null &&
                !file.getContentType().isEmpty() &&
                file.getOriginalFilename() != null &&
                !file.getOriginalFilename().isEmpty() &&
                file.getOriginalFilename().contains(".") &&
                isAllowedFileExtension(getFileExtension(file.getOriginalFilename()));
    }

    public static String getFileExtension(String fileName) {
        return fileName != null && !fileName.isEmpty() ? fileName.substring(fileName.lastIndexOf(".")) : "";
    }

    public static Boolean isAllowedFileExtension(String fileExtension) {
        boolean isEmptyFileExtension = fileExtension == null || fileExtension.isBlank();
        if (isEmptyFileExtension) {
            return false;
        }

        for (String allowedExtension : StorageConstant.ALLOWED_FILE_EXTENSIONS) {
            if (fileExtension.equalsIgnoreCase(allowedExtension)) {
                return true;
            }
        }

        return false;
    }

//    public static String getObjectName(String fileExtension, AttachmentParentType attachmentFor, String fileName) { //TODO: need clarification
//        String uniqueFileName = String.format("%s_%s", UUID.randomUUID(), fileName);
//        return String.format(StorageConstant.ATTACHMENT_FOLDER_TEMPLATE,
//                getFolderNameByFileExtension(fileExtension),
//                attachmentFor.name().toLowerCase(),
//                uniqueFileName);
//    }

    public static String getFolderNameByFileExtension(String fileExtension) {
        return switch (fileExtension.trim().toLowerCase()) {
            case ".png", ".jpg" -> StorageConstant.IMAGE_FOLDER_NAME;
            case ".pdf" -> StorageConstant.PDF_FOLDER_NAME;
            case ".docx" -> StorageConstant.WORD_FOLDER_NAME;
            case ".xlsx" -> StorageConstant.EXCEL_FOLDER_NAME;
            default -> "";
        };
    }
}