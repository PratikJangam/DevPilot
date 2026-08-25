package com.devpilot.backend.security;

import com.devpilot.backend.exception.ResourceNotFoundException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class CurrentUser {

    public AppUserPrinciple require(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !(auth.getPrincipal() instanceof AppUserPrinciple principle)){
            throw new ResourceNotFoundException( "Not Authenticated");
        }

        return principle;
    }
}
