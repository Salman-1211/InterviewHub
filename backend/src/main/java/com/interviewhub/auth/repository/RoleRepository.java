package com.interviewhub.auth.repository;

import com.interviewhub.common.enums.RoleType;
import org.springframework.data.jpa.repository.JpaRepository;

import com.interviewhub.auth.entity.Role;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role,Long> {

    Optional<Role> findByRoleName(RoleType roleName);

}
