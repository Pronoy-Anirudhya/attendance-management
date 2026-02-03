package com.bracits.payrollmybrac.service;

import com.bracits.payrollmybrac.dto.response.CurrentUser;
import io.micrometer.common.lang.Nullable;

import java.util.List;

public interface JwtSecurityContextService {
    @Nullable
    CurrentUser getCurrentUser();

//    @Nullable
//    <T> T getClaim(String claimName, Class<T> type);
//
//    List<String> getCurrentUserRoles();
}
