package com.example.PaginationCursor.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class StudentResponse {

    private Long id;
    private String name;
    private String email;
    private String department;
    private LocalDate joiningDate;
}
