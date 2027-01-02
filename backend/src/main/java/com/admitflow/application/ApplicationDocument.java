package com.admitflow.application;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="application_document")
public class ApplicationDocument {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="application_id",nullable=false) private Long applicationId;
    @Column(name="institution_id",nullable=false) private Long institutionId;
    @Column(name="document_type",nullable=false,length=100) private String documentType;
    @Column(name="original_filename",nullable=false,length=255) private String originalFilename;
    @Column(name="storage_key",nullable=false,unique=true,length=500) private String storageKey;
    @Column(name="content_type",length=150) private String contentType;
    @Column(name="file_size",nullable=false) private Long fileSize;
    @Column(name="verification_status",nullable=false,length=20) private String verificationStatus="PENDING";
    @Column(name="rejection_reason") private String rejectionReason;
    @Column(name="verified_by") private Long verifiedBy;
    @Column(name="verified_at") private LocalDateTime verifiedAt;
    @Column(name="uploaded_at",nullable=false) private LocalDateTime uploadedAt;
    protected ApplicationDocument() {}
    @PrePersist void create(){uploadedAt=LocalDateTime.now();}
    public Long getId(){return id;} public Long getApplicationId(){return applicationId;}
    public void setApplicationId(Long v){applicationId=v;} public Long getInstitutionId(){return institutionId;}
    public void setInstitutionId(Long v){institutionId=v;} public String getDocumentType(){return documentType;}
    public void setDocumentType(String v){documentType=v;} public String getOriginalFilename(){return originalFilename;}
    public void setOriginalFilename(String v){originalFilename=v;} public String getStorageKey(){return storageKey;}
    public void setStorageKey(String v){storageKey=v;} public String getContentType(){return contentType;}
    public void setContentType(String v){contentType=v;} public Long getFileSize(){return fileSize;}
    public void setFileSize(Long v){fileSize=v;} public String getVerificationStatus(){return verificationStatus;}
    public void setVerificationStatus(String v){verificationStatus=v;} public String getRejectionReason(){return rejectionReason;}
    public void setRejectionReason(String v){rejectionReason=v;} public Long getVerifiedBy(){return verifiedBy;}
    public void setVerifiedBy(Long v){verifiedBy=v;} public LocalDateTime getVerifiedAt(){return verifiedAt;}
    public void setVerifiedAt(LocalDateTime v){verifiedAt=v;} public LocalDateTime getUploadedAt(){return uploadedAt;}
}