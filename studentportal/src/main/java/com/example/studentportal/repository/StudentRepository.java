package com.example.studentportal.repository;

import com.example.studentportal.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * StudentRepository — Data Access Layer.
 *
 * Extends JpaRepository which gives us out-of-the-box:
 *   save(), findAll(), findById(), deleteById(), existsById(), count()
 *
 * Custom methods below follow Spring Data's method-naming convention:
 *   Spring auto-generates the SQL query from the method name.
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    /**
     * Find a student by their unique roll number.
     * Used in service layer to check duplicates.
     *   Generated SQL: SELECT * FROM students WHERE roll = ?
     */
    Optional<Student> findByRoll(Long roll);

    /**
     * Check if a roll number already exists — lightweight existence check.
     *   Generated SQL: SELECT COUNT(*) FROM students WHERE roll = ?
     */
    boolean existsByRoll(Long roll);

    /**
     * Check if roll exists for a student OTHER than the given ID.
     * Used during update to allow keeping the same roll number.
     *   Generated SQL: SELECT COUNT(*) FROM students WHERE roll = ? AND id != ?
     */
    boolean existsByRollAndIdNot(Long roll, Long id);

    /**
     * Search students by name (case-insensitive, partial match).
     *   Generated SQL: SELECT * FROM students WHERE LOWER(name) LIKE LOWER('%keyword%')
     */
    List<Student> findByNameContainingIgnoreCase(String name);

    /**
     * Filter students by course.
     *   Generated SQL: SELECT * FROM students WHERE LOWER(course) = LOWER(?)
     */
    List<Student> findByCourseIgnoreCase(String course);

    /**
     * Filter students by year.
     */
    List<Student> findByYear(int year);
}