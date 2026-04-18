package dev.jonathan.spring_auth.config.security;

import java.util.List;
import java.util.UUID;

public record JwtUserData(UUID userId, String email, List<String> roles) {

}
