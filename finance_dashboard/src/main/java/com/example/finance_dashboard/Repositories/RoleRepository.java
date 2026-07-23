package com.example.finance_dashboard.Repositories;

import com.example.finance_dashboard.Entity.Role;
import com.example.finance_dashboard.enums.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role,Long> {
    Optional<Role> findByName(RoleName name);
}
