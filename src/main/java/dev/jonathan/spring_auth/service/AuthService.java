package dev.jonathan.spring_auth.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import dev.jonathan.spring_auth.config.security.TokenConfig;
import dev.jonathan.spring_auth.domain.entity.RefreshTokenEntity;
import dev.jonathan.spring_auth.domain.entity.UserEntity;
import dev.jonathan.spring_auth.dto.request.LoginRequest;
import dev.jonathan.spring_auth.dto.request.RegisterRequest;
import dev.jonathan.spring_auth.exception.InvalidFieldsException;
import dev.jonathan.spring_auth.repository.RefreshTokenRepository;
import dev.jonathan.spring_auth.repository.UserRepository;
import dev.jonathan.spring_auth.util.InvalidField;

@Service
public class AuthService {
  private final UserRepository userRepository;
  private final RefreshTokenRepository refreshTokenRepository;

  private final PasswordEncoder passwordEncoder;

  private final UserRoleService userRoleService;
  private final CookieService cookieService;

  private final AuthenticationManager authenticationManager;
  private final TokenConfig tokenConfig;

  public AuthService(UserRepository userRepository, RefreshTokenRepository refreshTokenRepository,
      PasswordEncoder passwordEncoder,
      CookieService cookieService, UserRoleService userRoleService,
      AuthenticationManager authenticationManager, TokenConfig tokenConfig) {
    this.userRepository = userRepository;
    this.refreshTokenRepository = refreshTokenRepository;

    this.passwordEncoder = passwordEncoder;

    this.cookieService = cookieService;
    this.userRoleService = userRoleService;

    this.authenticationManager = authenticationManager;
    this.tokenConfig = tokenConfig;
  }

  public UserEntity register(RegisterRequest request) {
    List<InvalidField> invalidFields = new ArrayList<>();

    if (!request.password().equals(request.confirmPassword()))
      invalidFields.add(new InvalidField("confirmPassword", "***", "As senhas não conferem"));

    if (userRepository.existsByEmail(request.email()))
      invalidFields
          .add(new InvalidField("email", request.email(), "Este e-mail já está cadastrado em nossa plataforma."));

    if (!invalidFields.isEmpty())
      throw new InvalidFieldsException(invalidFields);

    UserEntity user = new UserEntity();
    user.setFullName(request.fullName());
    user.setEmail(request.email());
    user.setPassword(passwordEncoder.encode(request.password()));
    user.setIsActive(true);
    user.setRoles(userRoleService.getDefaultRolesEntities());

    return userRepository.save(user);
  }

  public HttpHeaders login(LoginRequest request) {
    UsernamePasswordAuthenticationToken userAndPass = new UsernamePasswordAuthenticationToken(request.email(),
        request.password());
    Authentication authentication = authenticationManager.authenticate(userAndPass);

    UserEntity user = (UserEntity) authentication.getPrincipal();
    String token = tokenConfig.generateToken(user);
    String refreshToken = tokenConfig.generateRefreshToken(user);

    refreshTokenRepository.save(new RefreshTokenEntity(user, request.deviceId(), refreshToken));

    ResponseCookie jwtCookie = cookieService.createHttpOnlyCookie(
        "jwt_token",
        token,
        (int) tokenConfig.getTokenExpirationTime().toSeconds());
    ResponseCookie refreshTokenCookie = cookieService.createHttpOnlyCookie(
        "refresh_token",
        refreshToken,
        (int) tokenConfig.getRefreshTokenExpirationTime().toSeconds());

    HttpHeaders headers = new HttpHeaders();
    headers.add(HttpHeaders.SET_COOKIE, jwtCookie.toString());
    headers.add(HttpHeaders.SET_COOKIE, refreshTokenCookie.toString());

    return headers;
  }

  public HttpHeaders refresh(String refreshToken) {
    if (!tokenConfig.validateRefreshToken(refreshToken)) {
      throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,
          "Houve um erro ao validar o refresh token ou ele está expirado.");
    }

    RefreshTokenEntity refreshTokenEntity = refreshTokenRepository.findByToken(refreshToken)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token inexistente."));

    UserEntity user = refreshTokenEntity.getUser();

    String newTokenJwt = tokenConfig.generateToken(user);
    String newRefreshToken = tokenConfig.generateRefreshToken(user);

    refreshTokenEntity.setToken(newRefreshToken);
    refreshTokenRepository.save(refreshTokenEntity);

    ResponseCookie jwtCookie = cookieService.createHttpOnlyCookie("jwt_token", newTokenJwt,
        (int) tokenConfig.getTokenExpirationTime().toSeconds());

    ResponseCookie refreshTokenCookie = cookieService.createHttpOnlyCookie("refresh_token", newRefreshToken,
        (int) tokenConfig.getRefreshTokenExpirationTime().toSeconds());

    HttpHeaders headers = new HttpHeaders();
    headers.add(HttpHeaders.SET_COOKIE, jwtCookie.toString());
    headers.add(HttpHeaders.SET_COOKIE, refreshTokenCookie.toString());

    return headers;
  }

  public HttpHeaders logout(String refreshToken) {
    refreshTokenRepository.findByToken(refreshToken)
        .ifPresent(refreshTokenRepository::delete);

    ResponseCookie removeJwtCookie = cookieService.createRemoveCookie("jwt_token");
    ResponseCookie removeRefreshCookie = cookieService.createRemoveCookie("refresh_token");

    HttpHeaders headers = new HttpHeaders();
    headers.add(HttpHeaders.SET_COOKIE, removeJwtCookie.toString());
    headers.add(HttpHeaders.SET_COOKIE, removeRefreshCookie.toString());

    return headers;
  }
}
