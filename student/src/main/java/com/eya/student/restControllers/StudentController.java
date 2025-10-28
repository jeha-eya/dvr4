package com.eya.student.restControllers;

import com.eya.student.dto.APIResponseDto;
import com.eya.student.dto.StudentDto;
import com.eya.student.service.StudentService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/Students")

public class StudentController {

    private final StudentService studentService;
    private StudentService teachersService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("{id}")
    public ResponseEntity<APIResponseDto> getstudentById(@PathVariable("id") Long id )
    {
        return new ResponseEntity<APIResponseDto>(
                studentService.getstudentById(id), HttpStatus.OK);
    }
}

