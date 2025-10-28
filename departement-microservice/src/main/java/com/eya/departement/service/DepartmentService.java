package com.eya.departement.service;

import com.eya.departement.dto.DepartmentDto;

public interface DepartmentService {
    //DepartmentDto findByDepCode(String code);

    DepartmentDto getDepartmentByCode(String code);
}
