package com.example.PaginationCursor.repository;

import com.example.PaginationCursor.entity.Student;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface  StudentRepository extends JpaRepository<Student, Long> {

    @Query("SELECT s FROM Student s ORDER BY s.id ASC")
    List<Student> findFirstPage(Pageable pageable);

    @Query("SELECT s FROM Student s WHERE s.id > :cursor ORDER BY s.id ASC")
    List<Student> findNextPage(@Param("cursor") Long cursor, Pageable pageable);

}
