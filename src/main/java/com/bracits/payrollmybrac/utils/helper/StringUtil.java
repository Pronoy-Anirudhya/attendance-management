package com.bracits.payrollmybrac.utils.helper;

public class StringUtil {
    private StringUtil() {}

    public static boolean isNullOrEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    public static String capitalize(String str) {
        if (isNullOrEmpty(str)) {
            return str;
        }

        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    public static boolean isNumber(String searchTerm){
        if(searchTerm == null){
            return false;
        }
        if(searchTerm.isEmpty()){
            return false;
        }

        return searchTerm.matches("\\d+");
    }

    public static String trim(String value) {
      return value != null ? value.trim() : null;
    }

    public static String trimToNull(String value) {
      String trimmed = trim(value);
      if (trimmed == null || trimmed.isEmpty()) {
        return null;
      }
      return trimmed;
    }

    public static String trimToLowerCase(String value) {
      return value != null ? value.trim().toLowerCase() : null;
    }

    public static String firstNonBlank(String... values) {
      if (values == null) {
        return null;
      }
      for (String value : values) {
        if (value != null && !value.isBlank()) {
          return value;
        }
      }
      return null;
    }
}
