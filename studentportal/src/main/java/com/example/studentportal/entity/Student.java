package com.example.studentportal.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Column(nullable = false)
    private String name;

    @NotNull(message = "Roll number is required")
    @Column(nullable = false, unique = true)   // DB-level uniqueness
    private Long roll;

    @NotBlank(message = "Qualification is required")
    private String qualification;

    @NotBlank(message = "Course is required")
    private String course;

    @Min(value = 1, message = "Year must be at least 1")
    @Max(value = 5, message = "Year must not exceed 5")
    private int year;

    private Long hallTicketNo;

 
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "college_id")
    private College college;

    /**
     * OneToOne: One student → One certificate.
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "certificate_id")
    private Certificate certificate;

    // ─── Constructors ──────────────────────────────────────────────────────────
    public Student() {}

    public Student(String name, Long roll, String qualification,
                   String course, int year, Long hallTicketNo) {
        this.name          = name;
        this.roll          = roll;
        this.qualification = qualification;
        this.course        = course;
        this.year          = year;
    }

    // ─── Getters & Setters ─────────────────────────────────────────────────────
    public Long getId()                        { return id; }
    public void setId(Long id)                 { this.id = id; }

    public String getName()                    { return name; }
    public void setName(String name)           { this.name = name; }

    public Long getRoll()                      { return roll; }
    public void setRoll(Long roll)             { this.roll = roll; }

    public String getQualification()           { return qualification; }
    public void setQualification(String q)     { this.qualification = q; }

    public String getCourse()                  { return course; }
    public void setCourse(String course)       { this.course = course; }

    public int getYear()                       { return year; }
    public void setYear(int year)              { this.year = year; }

    public Long getHallTicketNo()              { return hallTicketNo; }
    public void setHallTicketNo(Long h)        { this.hallTicketNo = h; }

    public College getCollege()                { return college; }
    public void setCollege(College college)    { this.college = college; }

    public Certificate getCertificate()            { return certificate; }
    public void setCertificate(Certificate cert)   { this.certificate = cert; }
}
