package com.bracits.payrollmybrac.utils.constant;

public class RouteConstant {

  private RouteConstant() {
  }

  //PUBLIC resource paths
  public static final String AUTH_BASE_PATH = "/api/auth";
  public static final String SWAGGER_BASE_PATH = "/swagger";
  public static final String SWAGGER_V3_API_DOCS_PATH = "/v3/api-docs";
  public static final String SWAGGER_WEBJARS_PATH = "/webjars";
  public static final String SWAGGER_UI_PATH = "/swagger-ui";

  public static final String BASE_PATH = "/api";
  public static final String PATH_ID = "/{id}";
  public static final String PATH_BULK = "/bulk";
  public static final String DETAILS = "/details";
  public static final String ARCHIVE = "/archive";
  public static final String BASIC_INFO = "/basic-info";
  public static final String IMPORT = "/import";

  //Product Module
  public static final String PRODUCT_MODULE_BASE_PATH = BASE_PATH + "/product-modules";

  //Attachment
  public static final String ATTACHMENT_BASE_PATH = BASE_PATH + "/attachments";
  public static final String UPLOAD_ATTACHMENT_API = "/upload";
  public static final String BULK_UPLOAD_API = "/bulk-upload";
  public static final String GET_PRESIGNED_URL_API = "/presigned-url/{storageObjectName}";

  //Audit Trail
  public static final String AUDIT_LOG_BASE_PATH = BASE_PATH + "/audit-logs";
}