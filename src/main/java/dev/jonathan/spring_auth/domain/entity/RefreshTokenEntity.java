package dev.jonathan.spring_auth.domain.entity;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import dev.jonathan.spring_auth.domain.id.RefreshTokenId;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_refresh_tokens")
@IdClass(RefreshTokenId.class)
public class RefreshTokenEntity {
  @Id
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", referencedColumnName = "id", nullable = false)
  @OnDelete(action = OnDeleteAction.CASCADE)
  private UserEntity user;

  @Id
  @Column(name = "device_id", nullable = false, length = 255)
  private String deviceId;

  @Column(name = "token", nullable = false, length = 255)
  private String token;

  public RefreshTokenEntity() {
  }

  public RefreshTokenEntity(UserEntity user, String deviceId, String token) {
    this.user = user;
    this.deviceId = deviceId;
    this.token = token;
  }

  public UserEntity getUser() {
    return user;
  }

  public void setUser(UserEntity user) {
    this.user = user;
  }

  public String getToken() {
    return token;
  }

  public void setToken(String token) {
    this.token = token;
  }

  public String getDeviceId() {
    return deviceId;
  }

  public void setDeviceId(String deviceId) {
    this.deviceId = deviceId;
  }
}
