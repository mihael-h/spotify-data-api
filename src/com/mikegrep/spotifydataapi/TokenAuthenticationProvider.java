package com.mikegrep.spotifydataapi;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken;
import org.springframework.stereotype.Component;

import java.util.Collections;

@Component
public class TokenAuthenticationProvider implements AuthenticationProvider {
    private final Dotenv dotenv = Dotenv.load();
    private final String xAuthKey = dotenv.get("X_AUTH");

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String customToken = (String) authentication.getPrincipal();

        return getValidationToken(customToken);
    }

    private Authentication getValidationToken(String customToken)  {
        if (customToken != null && customToken.equals(xAuthKey))
            return new PreAuthenticatedAuthenticationToken(
                    xAuthKey,
                    null,
                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"))
            );
        else
            return null;
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return PreAuthenticatedAuthenticationToken.class.equals(authentication);
    }
}
