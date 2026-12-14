package com.jie.saas.repository;

import com.jie.saas.infrastructure.persistence.entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<RoleEntity, Long> {

    Optional<RoleEntity> findByTenantIdAndCode(Long tenantId, String code);

    List<RoleEntity> findByTenantId(Long tenantId);
}