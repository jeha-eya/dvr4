package com.eya.departement.repos;

import com.eya.departement.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    Department findByDepCode(String code);
}
