package com.example.studentportal.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "certificates")
public class Certificate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String certificateName;
    private int issuedYear;

    // ─── Constructors ──────────────────────────────────────────────────────────
    public Certificate() {}

    public Certificate(String certificateName, int issuedYear) {
        this.certificateName = certificateName;
        this.issuedYear      = issuedYear;
    }

    // ─── Getters & Setters ─────────────────────────────────────────────────────
    public Long getId()                                { return id; }
    public void setId(Long id)                         { this.id = id; }

    public String getCertificateName()                 { return certificateName; }
    public void setCertificateName(String name)        { this.certificateName = name; }

    public int getIssuedYear()                         { return issuedYear; }
    public void setIssuedYear(int issuedYear)          { this.issuedYear = issuedYear; }
}
