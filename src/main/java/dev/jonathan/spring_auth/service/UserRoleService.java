package dev.jonathan.spring_auth.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import dev.jonathan.spring_auth.domain.entity.RoleEntity;
import dev.jonathan.spring_auth.domain.enums.UserRole;
import dev.jonathan.spring_auth.repository.RoleRepository;

@Service
public class UserRoleService {

  private final RoleRepository roleRepository;
  private Map<UserRole, RoleEntity> roles;

  public UserRoleService(RoleRepository roleRepository) {
    this.roleRepository = roleRepository;
  }

  public RoleEntity getRoleEntity(UserRole role) {
    if (this.roles == null) {
      List<RoleEntity> roles = roleRepository.findAll();
      this.roles = roles.stream().collect(Collectors.toMap(RoleEntity::getName, Function.identity()));
    }

    return roles.get(UserRole.USER);
  }

  public List<RoleEntity> getDefaultRolesEntities() {
    if (this.roles == null) {
      List<RoleEntity> roles = roleRepository.findAll();
      this.roles = roles.stream().collect(Collectors.toMap(RoleEntity::getName, Function.identity()));
    }

    List<RoleEntity> roles = new ArrayList<>();
    roles.add(this.roles.get(UserRole.USER));
    return roles;
  }
}
