package com.bracits.payrollmybrac.utils.constant;

import java.util.Set;

public class AppConstant {

  public static final Set<String> PRIVILEGED_ROLES =
      Set.of("ROLE_ADMIN", "ROLE_SUPER_ADMIN");

  // User
  public static final String USER = "User";
  public static final String USERS = "Users";

  private AppConstant() {
  }

  // Product Module
  public static final String PRODUCT_MODULE = "Product Module";

  // Attachment
  public static final String ATTACHMENT = "Attachment";
  public static final String BULK_ATTACHMENT_UPLOAD = "Bulk attachment upload";
  public static final String UPDATE_ATTACHMENT = "Update attachment";

  // Audit Log
  public static final String AUDIT_LOG = "Audit Log";
}