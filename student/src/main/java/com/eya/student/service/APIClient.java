package com.eya.student.service;

import com.eya.student.dto.DepartmentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


//@FeignClient(url = "http://localhost:8089", value = "DEPARTMENT-MICROSERVICE")
//@FeignClient(name = "DEPARTMENT-MICROSERVICE",fallback = DeptFallBack.class)
@FeignClient(name = "DEPARTMENT-MICROSERVICE")
public interface APIClient {
    @GetMapping("api/departments/{department-code}")
    DepartmentDto getDepByCode(@PathVariable("department-code") String departmentCode );
}
