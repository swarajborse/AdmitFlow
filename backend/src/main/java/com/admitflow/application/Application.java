package com.admitflow.application;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "application")
public class Application {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="institution_id", nullable=false) private Long institutionId;
    @Column(name="course_id", nullable=false) private Long courseId;
    @Column(name="batch_id", nullable=false) private Long batchId;
    @Column(name="applicant_name", nullable=false, length=150) private String applicantName;
    @Column(nullable=false, length=150) private String email;
    @Column(nullable=false, length=20) private String phone;
    @Column(name="date_of_birth", nullable=false) private LocalDate dateOfBirth;
    @Column(name="education_level", nullable=false, length=80) private String educationLevel;
    @Column(nullable=false, length=30) private String status = "SUBMITTED";
    @Column(name="submitted_at", nullable=false) private LocalDateTime submittedAt;
    @Column(name="updated_at", nullable=false) private LocalDateTime updatedAt;
    protected Application() {}
    @PrePersist void create(){ submittedAt=LocalDateTime.now(); updatedAt=submittedAt; }
    @PreUpdate void update(){ updatedAt=LocalDateTime.now(); }
    public Long getId(){return id;} public Long getInstitutionId(){return institutionId;}
    public void setInstitutionId(Long v){institutionId=v;} public Long getCourseId(){return courseId;}
    public void setCourseId(Long v){courseId=v;} public Long getBatchId(){return batchId;}
    public void setBatchId(Long v){batchId=v;} public String getApplicantName(){return applicantName;}
    public void setApplicantName(String v){applicantName=v;} public String getEmail(){return email;}
    public void setEmail(String v){email=v;} public String getPhone(){return phone;}
    public void setPhone(String v){phone=v;} public LocalDate getDateOfBirth(){return dateOfBirth;}
    public void setDateOfBirth(LocalDate v){dateOfBirth=v;} public String getEducationLevel(){return educationLevel;}
    public void setEducationLevel(String v){educationLevel=v;} public String getStatus(){return status;}
    public void setStatus(String v){status=v;} public LocalDateTime getSubmittedAt(){return submittedAt;}
}