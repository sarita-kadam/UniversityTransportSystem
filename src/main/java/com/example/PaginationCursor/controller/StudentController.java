package com.example.PaginationCursor.controller;


import com.example.PaginationCursor.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.PaginationCursor.validations.Validate;


import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;
    private final Validate validate;

    @GetMapping("/students")
    public ResponseEntity<Map<String, Object>> getStudents(
            @RequestParam(required = false) Long cursor,
            @RequestParam(defaultValue = "10") int limit
    ) {

        validate.validateUrlData(cursor, limit);

        Map<String, Object> response = studentService.getStudents(cursor, limit);

        List<?> students = (List<?>) response.get("students");

        if (students == null || students.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(response);
    }
}

