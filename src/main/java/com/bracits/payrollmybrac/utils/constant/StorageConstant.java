package com.bracits.payrollmybrac.utils.constant;

public class StorageConstant {
    private StorageConstant() {}

    //MinIO
    public static final String MINIO_ENDPOINT = "http://minioc-mf-ticket.bracits.com:9002";
    public static final String MINIO_ACCESS_KEY = "97weasdjhJHJhdjasdxxakdsd";
    public static final String MINIO_SECRET_KEY = "823kHJXyuTAdansdxxlaskdoq";
    public static final String MINIO_BUCKET_NAME = "mf-ticket-system";

    //Folder Template
    public static final String ATTACHMENT_FOLDER_TEMPLATE = "%s/%s/%s";
    public static final String IMAGE_FOLDER_NAME = "image";
    public static final String PDF_FOLDER_NAME = "pdf";
    public static final String WORD_FOLDER_NAME = "document";
    public static final String EXCEL_FOLDER_NAME = "spreadsheet";

    //Attachment Properties
    public static final String[] ALLOWED_FILE_EXTENSIONS = { ".png", ".jpg", ".jpeg", ".pdf", ".doc", ".docx", ".xls", ".xlsx" };
    public static final int PRESIGNED_URL_EXPIRATION_TIME_IN_MINUTES = 15;
    public static final int MAX_FILE_SIZE = 1024 * 1024 * 10;
    public static final int MAX_FILE_COUNT = 10;
}