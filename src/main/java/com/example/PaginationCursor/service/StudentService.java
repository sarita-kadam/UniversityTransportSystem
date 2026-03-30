package com.example.PaginationCursor.service;


import com.example.PaginationCursor.dto.StudentResponse;
import com.example.PaginationCursor.entity.Student;
import com.example.PaginationCursor.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.HashMap;


@Slf4j
@Service
@RequiredArgsConstructor
public class StudentService{

    private final StudentRepository studentRepository;

    public Map<String, Object> getStudents(Long cursor, int limit) {

        List<Student> students;

        if (cursor == null) {
            log.info("Fetching first page with limit {}", limit);
            students = studentRepository.findFirstPage(PageRequest.of(0, limit));
        } else {
            log.info("Fetching next page with cursor {} and limit {}", cursor, limit);
            students = studentRepository.findNextPage(cursor, PageRequest.of(0, limit));
        }

        List<StudentResponse> responseList = students.stream()
                .map(s -> new StudentResponse(
                        s.getId(),
                        s.getName(),
                        s.getEmail(),
                        s.getDepartment(),
                        s.getJoiningDate()
                ))
                .toList();

        String nextCursor = null;

        if (!responseList.isEmpty()) {
            Long lastId = responseList.get(responseList.size() - 1).getId();
            nextCursor = String.valueOf(lastId);
            log.info("Next cursor generated: {}", nextCursor);
        }

        Map<String, Object> response = new HashMap<>();
        response.put("students", responseList);
        response.put("cursor", nextCursor);

        return response;
    }
}
