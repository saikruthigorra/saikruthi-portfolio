package com.saikruthi.portfolio.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.validator.constraints.URL;

import java.time.LocalDateTime;

@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Project title is required.")
    @Size(max = 120, message = "Title must be 120 characters or fewer.")
    @Column(nullable = false, length = 120)
    private String title;

    @NotBlank(message = "Tech stack is required.")
    @Size(max = 180, message = "Tech stack must be 180 characters or fewer.")
    @Column(nullable = false, length = 180)
    private String techStack;

    @NotBlank(message = "Description is required.")
    @Size(max = 1500, message = "Description must be 1,500 characters or fewer.")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @NotBlank(message = "GitHub link is required.")
    @URL(message = "Enter a valid URL, for example https://github.com/username/repo.")
    @Size(max = 500, message = "GitHub link must be 500 characters or fewer.")
    @Column(nullable = false, length = 500)
    private String githubLink;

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

    public Project() {
    }

    public Project(String title, String techStack, String description, String githubLink, Integer displayOrder) {
        this.title = title;
        this.techStack = techStack;
        this.description = description;
        this.githubLink = githubLink;
        this.displayOrder = displayOrder;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTechStack() {
        return techStack;
    }

    public void setTechStack(String techStack) {
        this.techStack = techStack;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getGithubLink() {
        return githubLink;
    }

    public void setGithubLink(String githubLink) {
        this.githubLink = githubLink;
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
