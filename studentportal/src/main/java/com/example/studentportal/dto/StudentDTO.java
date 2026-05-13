package com.example.studentportal.dto;

import jakarta.validation.constraints.*;

public class StudentDTO {

    // ─── Core Student Fields ───────────────────────────────────────────────────
    private Long id;                        // null on create, populated on read/update

    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "Roll number is required")
    private Long roll;

    @NotBlank(message = "Qualification is required")
    private String qualification;

    @NotBlank(message = "Course is required")
    private String course;

    @Min(value = 1, message = "Year must be at least 1")
    @Max(value = 5, message = "Year must not exceed 5")
    private int year;

    private Long hallTicketNo;

    // ─── Relationship IDs (sent FROM frontend on create/update) ───────────────
    private Long collegeId;
    private Long certificateId;

    // ─── Relationship Display Names (sent TO frontend for table display) ───────
    private String collegeName;
    private String certificateName;

    // ─── Constructors ──────────────────────────────────────────────────────────
    public StudentDTO() {}

    // ─── Getters & Setters ─────────────────────────────────────────────────────
    public Long getId()                              { return id; }
    public void setId(Long id)                       { this.id = id; }

    public String getName()                          { return name; }
    public void setName(String name)                 { this.name = name; }

    public Long getRoll()                            { return roll; }
    public void setRoll(Long roll)                   { this.roll = roll; }

    public String getQualification()                 { return qualification; }
    public void setQualification(String q)           { this.qualification = q; }

    public String getCourse()                        { return course; }
    public void setCourse(String course)             { this.course = course; }

    public int getYear()                             { return year; }
    public void setYear(int year)                    { this.year = year; }

    public Long getHallTicketNo()                    { return hallTicketNo; }
    public void setHallTicketNo(Long h)              { this.hallTicketNo = h; }

    public Long getCollegeId()                       { return collegeId; }
    public void setCollegeId(Long collegeId)         { this.collegeId = collegeId; }

    public Long getCertificateId()                   { return certificateId; }
    public void setCertificateId(Long certId)        { this.certificateId = certId; }

    public String getCollegeName()                   { return collegeName; }
    public void setCollegeName(String collegeName)   { this.collegeName = collegeName; }

    public String getCertificateName()               { return certificateName; }
    public void setCertificateName(String certName)  { this.certificateName = certName; }
}
	