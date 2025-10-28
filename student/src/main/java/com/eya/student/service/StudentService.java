package com.eya.student.service;

import com.eya.student.dto.APIResponseDto;
import com.eya.student.dto.StudentDto;

public interface StudentService {

    APIResponseDto getstudentById(Long id);
}
