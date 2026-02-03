package com.bracits.payrollmybrac.dto.response;

import java.util.List;
import java.util.Map;
import java.util.Set;

public record CurrentUser(
        String sub,
        String preferredUsername,
        String name,
        String givenName,
        String familyName,
        String email,
        boolean emailVerified,
        List<String> aud,
        String azp,
        String scope,
        Set<String> realmRoles,
        Map<String, Set<String>> clientRoles
) {
}
