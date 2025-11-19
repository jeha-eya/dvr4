package com.eya.student.service;

import com.eya.student.dto.DepartmentDto;
import org.springframework.stereotype.Component;

@Component
public class DeptFallBack implements APIClient{

    @Override
    public DepartmentDto getDepByCode(String departmentCode) {
        return null;
    }
}
