package com.example.studentportal.entity;

import jakarta.persistence.*;

/**
 * College Entity — STUB for integration with Sindhu's module.
 *
 * This is a minimal placeholder so Student.java can compile with
 * the @ManyToOne relationship. Replace this file with Sindhu's
 * full implementation when merging the team's code.
 *
 * DO NOT modify College's @Id field — Student stores college_id as FK.
 */
@Entity
@Table(name = "colleges")
public class College {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String collegeName;
    private String location;

    // ─── Constructors ──────────────────────────────────────────────────────────
    public College() {}

    public College(String collegeName, String location) {
        this.collegeName = collegeName;
        this.location    = location;
    }

    // ─── Getters & Setters ─────────────────────────────────────────────────────
    public Long getId()                            { return id; }
    public void setId(Long id)                     { this.id = id; }

    public String getCollegeName()                 { return collegeName; }
    public void setCollegeName(String collegeName) { this.collegeName = collegeName; }

    public String getLocation()                    { return location; }
    public void setLocation(String location)       { this.location = location; }
}
