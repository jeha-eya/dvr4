package com.eya.departement.service;

import com.eya.departement.dto.DepartmentDto;
import com.eya.departement.entities.Department;
import com.eya.departement.repos.DepartmentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class DepartementServiceImpl implements DepartmentService {


    private  DepartmentRepository departmentRepository;

    @Override
    public DepartmentDto getDepartmentByCode(String code) {
        Department dep = departmentRepository.findByDepCode(code);

        if (dep == null) {
            return null; // ou lever une exception
        }

        return new DepartmentDto(
                dep.getId(),
                dep.getDepName(),
                dep.getDepCode()
        );
    }
}
