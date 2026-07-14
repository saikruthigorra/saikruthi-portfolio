package com.saikruthi.portfolio.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Entity
@Table(name = "experiences")
public class Experience {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Role/title is required.")
    @Size(max = 140, message = "Role/title must be 140 characters or fewer.")
    @Column(nullable = false, length = 140)
    private String role;

    @NotBlank(message = "Organization/company is required.")
    @Size(max = 180, message = "Organization/company must be 180 characters or fewer.")
    @Column(nullable = false, length = 180)
    private String organization;

    @Size(max = 120, message = "Location must be 120 characters or fewer.")
    @Column(length = 120)
    private String location;

    @NotBlank(message = "Type is required, for example Internship, Training, Teaching, Freelance, Project Role.")
    @Size(max = 80, message = "Type must be 80 characters or fewer.")
    @Column(nullable = false, length = 80)
    private String experienceType;

    @NotBlank(message = "Period is required, for example Jan 2026 - Present.")
    @Size(max = 80, message = "Period must be 80 characters or fewer.")
    @Column(nullable = false, length = 80)
    private String period;

    @NotBlank(message = "Summary is required.")
    @Size(max = 900, message = "Summary must be 900 characters or fewer.")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String summary;

    @NotBlank(message = "Highlights are required.")
    @Size(max = 1500, message = "Highlights must be 1,500 characters or fewer.")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String highlights;

    @NotNull(message = "Display order is required.")
    @Min(value = 0, message = "Display order cannot be negative.")
    @Max(value = 999, message = "Display order must be lower than 1,000.")
    @Column(nullable = false)
    private Integer displayOrder = 0;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    public Experience() {
    }

    public Experience(String role, String organization, String location, String experienceType, String period, String summary, String highlights, Integer displayOrder) {
        this.role = role;
        this.organization = organization;
        this.location = location;
        this.experienceType = experienceType;
        this.period = period;
        this.summary = summary;
        this.highlights = highlights;
        this.displayOrder = displayOrder;
    }

    @Transient
    public List<String> getHighlightsList() {
        if (highlights == null || highlights.isBlank()) {
            return List.of();
        }
        return Arrays.stream(highlights.split("\\r?\\n|;"))
                .map(String::trim)
                .filter(item -> !item.isBlank())
                .toList();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getOrganization() {
        return organization;
    }

    public void setOrganization(String organization) {
        this.organization = organization;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getExperienceType() {
        return experienceType;
    }

    public void setExperienceType(String experienceType) {
        this.experienceType = experienceType;
    }

    public String getPeriod() {
        return period;
    }

    public void setPeriod(String period) {
        this.period = period;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getHighlights() {
        return highlights;
    }

    public void setHighlights(String highlights) {
        this.highlights = highlights;
    }

    public Integer getDisplayOrder() {
        return displayOrder;
    }

    public void setDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
