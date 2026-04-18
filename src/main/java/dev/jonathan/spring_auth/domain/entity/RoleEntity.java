package dev.jonathan.spring_auth.domain.entity;

import org.springframework.security.core.GrantedAuthority;

import dev.jonathan.spring_auth.domain.enums.UserRole;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_roles")
public class RoleEntity implements GrantedAuthority {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, unique = true)
  private UserRole name;

  @Override
  public String getAuthority() {
    return name.toString();
  }

  public RoleEntity() {
  }

  public RoleEntity(Integer id, UserRole name) {
    this.id = id;
    this.name = name;
  }

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public UserRole getName() {
    return name;
  }

  public void setName(UserRole name) {
    this.name = name;
  }
}
