package dev.jonathan.spring_auth.service;

import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Service;

@Service
public class CookieService {

  public ResponseCookie createHttpOnlyCookie(String name, String value, int expiration) {
    return ResponseCookie.from(name, value)
        .path("/")
        .httpOnly(true)
        .maxAge(expiration)
        .sameSite("Lax")
        .build();
  }

  public ResponseCookie createRemoveCookie(String name) {
    return ResponseCookie.from(name, "")
        .path("/")
        .maxAge(0)
        .build();
  }
}