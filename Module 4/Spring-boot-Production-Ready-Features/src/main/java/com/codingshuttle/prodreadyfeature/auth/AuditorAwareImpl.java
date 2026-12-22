package com.codingshuttle.prodreadyfeature.auth;

import org.springframework.data.domain.AuditorAware;

import java.util.Optional;

public class AuditorAwareImpl implements AuditorAware<String> {
    @Override
    public Optional<String> getCurrentAuditor() {
        // get security context
        // get authentication
        // get the principle
        // get the username from the principle
        return Optional.of("Hiteshbhai");
    }
}
