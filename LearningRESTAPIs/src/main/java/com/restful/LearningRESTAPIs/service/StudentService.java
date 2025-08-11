package com.restful.LearningRESTAPIs.service;

import com.restful.LearningRESTAPIs.dto.AddStudentDto;
import com.restful.LearningRESTAPIs.dto.StudentDto;

import java.util.List;
import java.util.Map;

public interface StudentService {
     StudentDto createNewStudent(AddStudentDto addStudentDto);

    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    void deleteStudentById(Long id);

    StudentDto updateStudent(Long id, AddStudentDto addStudentDto);

    StudentDto updatePartialStudent(Long id, Map<String, Object> updates);
}
