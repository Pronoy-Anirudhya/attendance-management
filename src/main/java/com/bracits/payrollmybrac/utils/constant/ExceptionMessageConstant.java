package com.bracits.payrollmybrac.utils.constant;

public class ExceptionMessageConstant {

  public static final String NOT_FOUND_TEMPLATE = "%s not found";
  public static final String ENTITY_NOT_FOUND_BY_ID = "%s not found with id: %s";
  public static final String ENTITY_NOT_FOUND_FOR_ID = "%s not found for %s with id: %s";
  public static final String ENTITIES_NOT_FOUND_BY_IDS = "%s not found with ids: %s";

  private ExceptionMessageConstant() {
  }

  public static final String ERROR_MESSAGE_CONSTANT = "%s error occurred due to %s";
  public static final String UNIQUE_MESSAGE_TEMPLATE = "%s must be unique";
  public static final String EMAIL_TEMPLATE_NOT_FOUND_BY_TYPE = "Email template not found by type: %s";

  public static final String NAME_ALREADY_TAKEN = "Name '%s' is already taken.";
  public static final String EMAIL_ALREADY_TAKEN = "Email '%s' is already taken.";
  public static final String ADMIN_AND_SYSTEM_EMAIL_DIFFERENT = "Admin email and System email must be different";
  public static final String USERNAME_ALREADY_TAKEN = "Username '%s' is already taken.";
  public static final String PIN_ALREADY_TAKEN = "Pin '%s' is already taken.";
  public static final String CURRENT_PASSWORD_INCORRECT = "Current password is incorrect.";
}
