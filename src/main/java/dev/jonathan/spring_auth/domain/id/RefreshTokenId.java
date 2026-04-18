package dev.jonathan.spring_auth.domain.id;

import java.util.UUID;

public class RefreshTokenId {
  private UUID user;
  private String deviceId;

  public UUID getUser() {
    return user;
  }

  public void setUser(UUID user) {
    this.user = user;
  }

  public String getDeviceId() {
    return deviceId;
  }

  public void setDeviceId(String deviceId) {
    this.deviceId = deviceId;
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((user == null) ? 0 : user.hashCode());
    result = prime * result + ((deviceId == null) ? 0 : deviceId.hashCode());
    return result;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj)
      return true;
    if (obj == null)
      return false;
    if (getClass() != obj.getClass())
      return false;
    RefreshTokenId other = (RefreshTokenId) obj;
    if (user == null) {
      if (other.user != null)
        return false;
    } else if (!user.equals(other.user))
      return false;
    if (deviceId == null) {
      if (other.deviceId != null)
        return false;
    } else if (!deviceId.equals(other.deviceId))
      return false;
    return true;
  }

  

}
