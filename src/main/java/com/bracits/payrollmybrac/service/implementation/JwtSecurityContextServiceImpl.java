package com.bracits.payrollmybrac.service.implementation;

import com.bracits.payrollmybrac.dto.response.CurrentUser;
import com.bracits.payrollmybrac.service.JwtSecurityContextService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class JwtSecurityContextServiceImpl implements JwtSecurityContextService {

    @Override
    public CurrentUser getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return null;
        }
        Object principal = auth.getPrincipal();
        if (principal instanceof CurrentUser user) {
            return user;
        }
        return null;
    }
}
