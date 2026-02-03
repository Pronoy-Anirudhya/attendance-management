package com.bracits.payrollmybrac.security;

import com.bracits.payrollmybrac.dto.response.CurrentUser;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
public class KeycloakJwtAuthenticationConverter implements Converter<Jwt, AbstractAuthenticationToken> {

    private final JwtGrantedAuthoritiesConverter defaultGrantedAuthoritiesConverter = new JwtGrantedAuthoritiesConverter();

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {
        Collection<GrantedAuthority> authorities = Stream.concat(
                defaultGrantedAuthoritiesConverter.convert(jwt).stream(),
                extractResourceRoles(jwt).stream()).collect(Collectors.toSet());

        CurrentUser currentUser = mapJwtToCurrentUser(jwt);

        return new UsernamePasswordAuthenticationToken(currentUser, jwt, authorities);
    }

    private CurrentUser mapJwtToCurrentUser(Jwt jwt) {
        Map<String, Object> realmAccess = jwt.getClaim("realm_access");
        Map<String, Object> resourceAccess = jwt.getClaim("resource_access");

        Set<String> realmRoles = Collections.emptySet();
        if (realmAccess != null && realmAccess.containsKey("roles")) {
            realmRoles = new HashSet<>((List<String>) realmAccess.get("roles"));
        }

        Map<String, Set<String>> clientRoles = new HashMap<>();
        if (resourceAccess != null) {
            for (Map.Entry<String, Object> entry : resourceAccess.entrySet()) {
                Map<String, Object> clientAccess = (Map<String, Object>) entry.getValue();
                if (clientAccess != null && clientAccess.containsKey("roles")) {
                    clientRoles.put(entry.getKey(), new HashSet<>((List<String>) clientAccess.get("roles")));
                }
            }
        }

        return new CurrentUser(
                jwt.getClaimAsString("sub"),
                jwt.getClaimAsString("preferred_username"),
                jwt.getClaimAsString("name"),
                jwt.getClaimAsString("given_name"),
                jwt.getClaimAsString("family_name"),
                jwt.getClaimAsString("email"),
                Boolean.TRUE.equals(jwt.getClaimAsBoolean("email_verified")),
                jwt.getClaimAsStringList("aud"),
                jwt.getClaimAsString("azp"),
                jwt.getClaimAsString("scope"),
                realmRoles,
                clientRoles);
    }

    @SuppressWarnings("unchecked")
    private Collection<GrantedAuthority> extractResourceRoles(Jwt jwt) {
        Map<String, Object> realmAccess = jwt.getClaim("realm_access");
        Map<String, Object> resourceAccess = jwt.getClaim("resource_access");

        Stream<GrantedAuthority> realmRoles = Stream.empty();
        if (realmAccess != null && realmAccess.containsKey("roles")) {
            Collection<String> roles = (Collection<String>) realmAccess.get("roles");
            realmRoles = roles.stream()
                    .map(role -> new SimpleGrantedAuthority("ROLE_" + role));
        }

        Stream<GrantedAuthority> clientRoles = Stream.empty();
        if (resourceAccess != null) {
            clientRoles = resourceAccess.entrySet().stream()
                    .flatMap(entry -> {
                        Map<String, Object> clientAccess = (Map<String, Object>) entry.getValue();
                        if (clientAccess != null && clientAccess.containsKey("roles")) {
                            Collection<String> roles = (Collection<String>) clientAccess.get("roles");
                            String client = entry.getKey();
                            return roles.stream()
                                    .map(role -> new SimpleGrantedAuthority(client + ":" + role));
                        }
                        return Stream.empty();
                    });
        }

        return Stream.concat(realmRoles, clientRoles).collect(Collectors.toSet());
    }
}
