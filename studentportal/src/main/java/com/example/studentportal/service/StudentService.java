package com.example.studentportal.service;

import com.example.studentportal.dto.StudentDTO;
import com.example.studentportal.entity.Certificate;
import com.example.studentportal.entity.College;
import com.example.studentportal.entity.Student;
import com.example.studentportal.exception.DuplicateRollException;
import com.example.studentportal.exception.StudentNotFoundException;
import com.example.studentportal.repository.StudentRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;


@Service
@Transactional   // All methods run inside a DB transaction by default
public class StudentService {

    private static final Logger log = LoggerFactory.getLogger(StudentService.class);

    @Autowired
    private StudentRepository studentRepo;

   
    @PersistenceContext
    private EntityManager em;

    // ──────────────────────────────────────────────────────────────────────────
    //  CREATE — Add a new student
    // ──────────────────────────────────────────────────────────────────────────
    public StudentDTO addStudent(StudentDTO dto) {
        log.info("Adding student with roll: {}", dto.getRoll());

        // Validation: roll number must be unique
        if (studentRepo.existsByRoll(dto.getRoll())) {
            throw new DuplicateRollException(
                "Roll number " + dto.getRoll() + " already exists."
            );
        }

        Student student = mapDtoToEntity(dto);
        Student saved   = studentRepo.save(student);

        log.info("Student saved with ID: {}", saved.getId());
        return mapEntityToDto(saved);
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  READ ALL — Retrieve every student
    // ──────────────────────────────────────────────────────────────────────────
    @Transactional(readOnly = true)   // readOnly = slight performance boost for reads
    public List<StudentDTO> getAllStudents() {
        log.info("Fetching all students");
        return studentRepo.findAll()
                .stream()
                .map(this::mapEntityToDto)
                .collect(Collectors.toList());
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  READ ONE — Get a single student by ID
    // ──────────────────────────────────────────────────────────────────────────
    @Transactional(readOnly = true)
    public StudentDTO getStudentById(Long id) {
        log.info("Fetching student with ID: {}", id);
        Student student = findStudentOrThrow(id);
        return mapEntityToDto(student);
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  UPDATE — Modify an existing student
    // ──────────────────────────────────────────────────────────────────────────
    public StudentDTO updateStudent(Long id, StudentDTO dto) {
        log.info("Updating student ID: {}", id);

        Student existing = findStudentOrThrow(id);

        // Validation: new roll number must not belong to a DIFFERENT student
        if (studentRepo.existsByRollAndIdNot(dto.getRoll(), id)) {
            throw new DuplicateRollException(
                "Roll number " + dto.getRoll() + " is already in use by another student."
            );
        }

        // Update fields
        existing.setName(dto.getName());
        existing.setRoll(dto.getRoll());
        existing.setQualification(dto.getQualification());
        existing.setCourse(dto.getCourse());
        existing.setYear(dto.getYear());
        existing.setHallTicketNo(dto.getHallTicketNo());

        // Update relationships if IDs are provided
        if (dto.getCollegeId() != null) {
            College college = em.find(College.class, dto.getCollegeId());
            existing.setCollege(college);
        } else {
            existing.setCollege(null);
        }

        if (dto.getCertificateId() != null) {
            Certificate cert = em.find(Certificate.class, dto.getCertificateId());
            existing.setCertificate(cert);
        } else {
            existing.setCertificate(null);
        }

        Student updated = studentRepo.save(existing);
        log.info("Student ID {} updated successfully", id);
        return mapEntityToDto(updated);
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  DELETE — Remove a student by ID
    // ──────────────────────────────────────────────────────────────────────────
    public void deleteStudent(Long id) {
        log.info("Deleting student ID: {}", id);
        findStudentOrThrow(id);   // throws if not found
        studentRepo.deleteById(id);
        log.info("Student ID {} deleted", id);
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  SEARCH — Find students by name
    // ──────────────────────────────────────────────────────────────────────────
    @Transactional(readOnly = true)
    public List<StudentDTO> searchByName(String name) {
        log.info("Searching students by name: {}", name);
        return studentRepo.findByNameContainingIgnoreCase(name)
                .stream()
                .map(this::mapEntityToDto)
                .collect(Collectors.toList());
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  PRIVATE HELPERS
    // ══════════════════════════════════════════════════════════════════════════

    /**
     * Fetch student or throw StudentNotFoundException.
     * Centralises the "student not found" check to avoid code duplication.
     */
    private Student findStudentOrThrow(Long id) {
        return studentRepo.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(
                    "Student with ID " + id + " not found."
                ));
    }

    /**
     * Convert StudentDTO → Student entity.
     * Resolves collegeId and certificateId to actual entity references.
     */
    private Student mapDtoToEntity(StudentDTO dto) {
        Student s = new Student();
        s.setName(dto.getName());
        s.setRoll(dto.getRoll());
        s.setQualification(dto.getQualification());
        s.setCourse(dto.getCourse());
        s.setYear(dto.getYear());
        s.setHallTicketNo(dto.getHallTicketNo());

        // Resolve College by ID (uses EntityManager — no separate repo needed)
        if (dto.getCollegeId() != null) {
            s.setCollege(em.find(College.class, dto.getCollegeId()));
        }

        // Resolve Certificate by ID
        if (dto.getCertificateId() != null) {
            s.setCertificate(em.find(Certificate.class, dto.getCertificateId()));
        }

        return s;
    }

    /**
     * Convert Student entity → StudentDTO.
     * Extracts only safe, serializable fields for the frontend.
     */
    private StudentDTO mapEntityToDto(Student s) {
        StudentDTO dto = new StudentDTO();
        dto.setId(s.getId());
        dto.setName(s.getName());
        dto.setRoll(s.getRoll());
        dto.setQualification(s.getQualification());
        dto.setCourse(s.getCourse());
        dto.setYear(s.getYear());
        dto.setHallTicketNo(s.getHallTicketNo());

        // Safely extract College info (null-check to avoid NullPointerException)
        if (s.getCollege() != null) {
            dto.setCollegeId(s.getCollege().getId());
            dto.setCollegeName(s.getCollege().getCollegeName());
        }

        // Safely extract Certificate info
        if (s.getCertificate() != null) {
            dto.setCertificateId(s.getCertificate().getId());
            dto.setCertificateName(s.getCertificate().getCertificateName());
        }

        return dto;
    }
}
