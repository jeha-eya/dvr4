package com.eya.student.service;

import com.eya.student.dto.APIResponseDto;
import com.eya.student.dto.DepartmentDto;
import com.eya.student.dto.StudentDto;
import com.eya.student.entities.Student;
import com.eya.student.repos.StudentRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.server.DelegatingServerHttpResponse;
import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;

@AllArgsConstructor
@Service
public class StudentServiceImpl implements StudentService {
    private StudentRepository studentRepository;
   // private WebClient webClient;
     private APIClient apiClient;
    public APIResponseDto getstudentById(Long id) {
        Student student = studentRepository.findById(id).get();

        /*DepartmentDto departmentDto = webClient.get()
                .uri("http://localhost:8089/api/departments/" +
                        student.getDepcode())
                .retrieve()
                .bodyToMono(DepartmentDto.class)
                .block();*/

        DepartmentDto departmentDto = apiClient.getDepByCode(student.getDepcode());
        if(departmentDto==null){
            String dname = "undefined*";}
        else{
            String dname= departmentDto.getDepName();}

        StudentDto studentDto = new StudentDto(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getSTUDclass(),
                student.getDepcode(),
                departmentDto.getDepName()
        );
        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setStudentDto(studentDto);
        apiResponseDto.setDepartmentDto(departmentDto);
        return apiResponseDto;
    }
}


