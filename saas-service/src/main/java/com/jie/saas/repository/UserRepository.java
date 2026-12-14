package com.jie.saas.repository;

import com.jie.saas.infrastructure.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findByTenantIdAndUsername(Long tenantId, String username);

    List<UserEntity> findByTenantId(Long tenantId);

    boolean existsByTenantIdAndUsername(Long tenantId, String username);
}