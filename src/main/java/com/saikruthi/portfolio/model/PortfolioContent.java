package com.saikruthi.portfolio.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.validator.constraints.URL;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Entity
@Table(name = "portfolio_content")
public class PortfolioContent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Owner name is required.")
    @Size(max = 120)
    @Column(nullable = false, length = 120)
    private String ownerName;

    @NotBlank(message = "Initials are required.")
    @Size(max = 8)
    @Column(nullable = false, length = 8)
    private String ownerInitials;

    @NotBlank(message = "Hero badge is required.")
    @Size(max = 160)
    @Column(nullable = false, length = 160)
    private String heroBadge;

    @NotBlank(message = "Hero heading is required.")
    @Size(max = 220)
    @Column(nullable = false, length = 220)
    private String heroHeading;

    @NotBlank(message = "Hero description is required.")
    @Size(max = 1200)
    @Column(nullable = false, columnDefinition = "TEXT")
    private String heroDescription;

    @NotBlank(message = "Primary button text is required.")
    @Size(max = 80)
    @Column(nullable = false, length = 80)
    private String primaryButtonText;

    @NotBlank(message = "Primary button URL is required.")
    @URL(message = "Primary button URL must be a valid URL.")
    @Size(max = 500)
    @Column(nullable = false, length = 500)
    private String primaryButtonUrl;

    @NotBlank(message = "Secondary button text is required.")
    @Size(max = 80)
    @Column(nullable = false, length = 80)
    private String secondaryButtonText;

    @NotBlank(message = "Secondary button URL is required.")
    @URL(message = "Secondary button URL must be a valid URL.")
    @Size(max = 500)
    @Column(nullable = false, length = 500)
    private String secondaryButtonUrl;

    @NotBlank(message = "Snapshot label is required.")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String snapshotLabel;

    @NotBlank(message = "Snapshot title is required.")
    @Size(max = 120)
    @Column(nullable = false, length = 120)
    private String snapshotTitle;

    @NotBlank(message = "Snapshot badge is required.")
    @Size(max = 80)
    @Column(nullable = false, length = 80)
    private String snapshotBadge;

    @NotBlank(message = "Primary focus label is required.")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String primaryFocusLabel;

    @NotBlank(message = "Primary focus text is required.")
    @Size(max = 220)
    @Column(nullable = false, length = 220)
    private String primaryFocusText;

    @NotBlank(message = "Metric one value is required.")
    @Size(max = 40)
    @Column(nullable = false, length = 40)
    private String metricOneValue;

    @NotBlank(message = "Metric one label is required.")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String metricOneLabel;

    @NotBlank(message = "Metric two value is required.")
    @Size(max = 40)
    @Column(nullable = false, length = 40)
    private String metricTwoValue;

    @NotBlank(message = "Metric two label is required.")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String metricTwoLabel;

    @NotBlank(message = "Builder mindset title is required.")
    @Size(max = 120)
    @Column(nullable = false, length = 120)
    private String builderMindsetTitle;

    @NotBlank(message = "Builder mindset description is required.")
    @Size(max = 500)
    @Column(nullable = false, columnDefinition = "TEXT")
    private String builderMindsetDescription;

    @NotBlank(message = "Projects kicker is required.")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String projectsKicker;

    @NotBlank(message = "Projects heading is required.")
    @Size(max = 180)
    @Column(nullable = false, length = 180)
    private String projectsHeading;

    @NotBlank(message = "Projects description is required.")
    @Size(max = 600)
    @Column(nullable = false, columnDefinition = "TEXT")
    private String projectsDescription;

    @NotBlank(message = "Experience kicker is required.")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String experienceKicker;

    @NotBlank(message = "Experience heading is required.")
    @Size(max = 180)
    @Column(nullable = false, length = 180)
    private String experienceHeading;

    @NotBlank(message = "Experience description is required.")
    @Size(max = 600)
    @Column(nullable = false, columnDefinition = "TEXT")
    private String experienceDescription;

    @NotBlank(message = "Job role is required.")
    @Size(max = 120)
    @Column(nullable = false, length = 120)
    private String jobRole;

    @NotBlank(message = "Company name is required.")
    @Size(max = 160)
    @Column(nullable = false, length = 160)
    private String companyName;

    @NotBlank(message = "Experience metric is required.")
    @Size(max = 120)
    @Column(nullable = false, length = 120)
    private String experienceMetric;

    @NotBlank(message = "Mentorship title is required.")
    @Size(max = 80)
    @Column(nullable = false, length = 80)
    private String mentorshipTitle;

    @NotBlank(message = "Mentorship description is required.")
    @Size(max = 400)
    @Column(nullable = false, columnDefinition = "TEXT")
    private String mentorshipDescription;

    @NotBlank(message = "Curriculum title is required.")
    @Size(max = 80)
    @Column(nullable = false, length = 80)
    private String curriculumTitle;

    @NotBlank(message = "Curriculum description is required.")
    @Size(max = 400)
    @Column(nullable = false, columnDefinition = "TEXT")
    private String curriculumDescription;

    @NotBlank(message = "Outcome title is required.")
    @Size(max = 80)
    @Column(nullable = false, length = 80)
    private String outcomeTitle;

    @NotBlank(message = "Outcome description is required.")
    @Size(max = 400)
    @Column(nullable = false, columnDefinition = "TEXT")
    private String outcomeDescription;

    @NotBlank(message = "Education kicker is required.")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String educationKicker;

    @NotBlank(message = "Degree one is required.")
    @Size(max = 160)
    @Column(nullable = false, length = 160)
    private String degreeOne;

    @NotBlank(message = "Institution one is required.")
    @Size(max = 160)
    @Column(nullable = false, length = 160)
    private String institutionOne;

    @NotBlank(message = "CGPA one is required.")
    @Size(max = 40)
    @Column(nullable = false, length = 40)
    private String cgpaOne;

    @NotBlank(message = "Degree two is required.")
    @Size(max = 160)
    @Column(nullable = false, length = 160)
    private String degreeTwo;

    @NotBlank(message = "Institution two is required.")
    @Size(max = 160)
    @Column(nullable = false, length = 160)
    private String institutionTwo;

    @NotBlank(message = "CGPA two is required.")
    @Size(max = 40)
    @Column(nullable = false, length = 40)
    private String cgpaTwo;

    @NotBlank(message = "Skills kicker is required.")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String skillsKicker;

    @NotBlank(message = "Skills heading is required.")
    @Size(max = 180)
    @Column(nullable = false, length = 180)
    private String skillsHeading;

    @NotBlank(message = "Skills list is required.")
    @Size(max = 700)
    @Column(nullable = false, length = 700)
    private String skillsCsv;

    @NotBlank(message = "Skills description is required.")
    @Size(max = 600)
    @Column(nullable = false, columnDefinition = "TEXT")
    private String skillsDescription;

    @NotBlank(message = "CTA kicker is required.")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String ctaKicker;

    @NotBlank(message = "CTA heading is required.")
    @Size(max = 220)
    @Column(nullable = false, length = 220)
    private String ctaHeading;

    @NotBlank(message = "CTA description is required.")
    @Size(max = 700)
    @Column(nullable = false, columnDefinition = "TEXT")
    private String ctaDescription;

    @NotBlank(message = "Footer text is required.")
    @Size(max = 300)
    @Column(nullable = false, length = 300)
    private String footerText;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    public PortfolioContent() {
    }

    public static PortfolioContent careerFocusedDefault(String linkedInUrl, String githubUrl) {
        PortfolioContent content = new PortfolioContent();
        content.setOwnerName("Saikruthi Gorra");
        content.setOwnerInitials("SG");
        content.setHeroBadge("Java Full-Stack Developer | B.Tech IT Student");
        content.setHeroHeading("I build secure Spring Boot applications that solve real business problems.");
        content.setHeroDescription("A career-focused portfolio showcasing hands-on Java, Spring Boot, REST APIs, SQL, and data-structures fundamentals. I combine project execution, teaching experience, and a continuous-learning mindset to contribute from day one.");
        content.setPrimaryButtonText("Message me on LinkedIn");
        content.setPrimaryButtonUrl(linkedInUrl);
        content.setSecondaryButtonText("View Code on GitHub");
        content.setSecondaryButtonUrl(githubUrl);
        content.setSnapshotLabel("Career Snapshot");
        content.setSnapshotTitle("Saikruthi Gorra");
        content.setSnapshotBadge("Spring Boot");
        content.setPrimaryFocusLabel("Primary Focus");
        content.setPrimaryFocusText("Java, REST APIs, SQL, MVC Architecture");
        content.setMetricOneValue("30+");
        content.setMetricOneLabel("Students mentored");
        content.setMetricTwoValue("8.2");
        content.setMetricTwoLabel("B.Tech CGPA");
        content.setBuilderMindsetTitle("Growth mindset");
        content.setBuilderMindsetDescription("Clean code, consistent practice, strong fundamentals, and the ability to explain technical ideas clearly to teams and learners.");
        content.setProjectsKicker("Dynamic Project Portfolio");
        content.setProjectsHeading("Practical projects with backend depth.");
        content.setProjectsDescription("Every project is stored in the database and managed through the admin dashboard, proving CRUD, validation, persistence, security, and deployment skills.");
        content.setExperienceKicker("Professional Experience");
        content.setExperienceHeading("Teaching experience that strengthened my engineering fundamentals.");
        content.setExperienceDescription("Mentoring students improved my communication, debugging discipline, and ability to simplify complex programming concepts.");
        content.setJobRole("Coding Instructor");
        content.setCompanyName("Sai Saritha Computer Technology");
        content.setExperienceMetric("30+ students mentored");
        content.setMentorshipTitle("Mentorship");
        content.setMentorshipDescription("Guided learners through programming basics, Java logic, SQL concepts, and project-based problem solving.");
        content.setCurriculumTitle("Concept Clarity");
        content.setCurriculumDescription("Explained technical topics with examples, exercises, and debugging steps that helped students learn confidently.");
        content.setOutcomeTitle("Result Focus");
        content.setOutcomeDescription("Helped students build confidence, understand code flow, and connect theory with real application behavior.");
        content.setEducationKicker("Education");
        content.setDegreeOne("B.Tech - Information Technology");
        content.setInstitutionOne("Anurag University");
        content.setCgpaOne("8.2 CGPA");
        content.setDegreeTwo("Diploma - Computer Science Engineering");
        content.setInstitutionTwo("Diploma in CSE");
        content.setCgpaTwo("9.4 CGPA");
        content.setSkillsKicker("Core Skills");
        content.setSkillsHeading("Backend-ready skills with full-stack execution.");
        content.setSkillsCsv("Java, Spring Boot, REST APIs, SQL, MySQL, Spring Security, Thymeleaf, Tailwind CSS, Data Structures & Algorithms, Git, Docker");
        content.setSkillsDescription("Comfortable with building CRUD systems, connecting databases, designing service layers, validating forms, securing admin routes, and deploying Java applications to the cloud.");
        content.setCtaKicker("Career Goals & Collaboration");
        content.setCtaHeading("Ready to contribute to Java full-stack teams and real-world products.");
        content.setCtaDescription("I am building my career with a strong focus on Java, Spring Boot, SQL, and clean backend logic. I am open to roles, internships, and projects where I can learn fast, solve problems, and deliver reliable software.");
        content.setFooterText("Built as a live Java Spring Boot portfolio with MySQL/TiDB, Thymeleaf, Tailwind CSS, Docker, and a secure admin dashboard.");
        return content;
    }

    @Transient
    public List<String> getSkillsList() {
        if (skillsCsv == null || skillsCsv.isBlank()) {
            return List.of();
        }
        return Arrays.stream(skillsCsv.split(","))
                .map(String::trim)
                .filter(skill -> !skill.isBlank())
                .toList();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getOwnerInitials() {
        return ownerInitials;
    }

    public void setOwnerInitials(String ownerInitials) {
        this.ownerInitials = ownerInitials;
    }

    public String getHeroBadge() {
        return heroBadge;
    }

    public void setHeroBadge(String heroBadge) {
        this.heroBadge = heroBadge;
    }

    public String getHeroHeading() {
        return heroHeading;
    }

    public void setHeroHeading(String heroHeading) {
        this.heroHeading = heroHeading;
    }

    public String getHeroDescription() {
        return heroDescription;
    }

    public void setHeroDescription(String heroDescription) {
        this.heroDescription = heroDescription;
    }

    public String getPrimaryButtonText() {
        return primaryButtonText;
    }

    public void setPrimaryButtonText(String primaryButtonText) {
        this.primaryButtonText = primaryButtonText;
    }

    public String getPrimaryButtonUrl() {
        return primaryButtonUrl;
    }

    public void setPrimaryButtonUrl(String primaryButtonUrl) {
        this.primaryButtonUrl = primaryButtonUrl;
    }

    public String getSecondaryButtonText() {
        return secondaryButtonText;
    }

    public void setSecondaryButtonText(String secondaryButtonText) {
        this.secondaryButtonText = secondaryButtonText;
    }

    public String getSecondaryButtonUrl() {
        return secondaryButtonUrl;
    }

    public void setSecondaryButtonUrl(String secondaryButtonUrl) {
        this.secondaryButtonUrl = secondaryButtonUrl;
    }

    public String getSnapshotLabel() {
        return snapshotLabel;
    }

    public void setSnapshotLabel(String snapshotLabel) {
        this.snapshotLabel = snapshotLabel;
    }

    public String getSnapshotTitle() {
        return snapshotTitle;
    }

    public void setSnapshotTitle(String snapshotTitle) {
        this.snapshotTitle = snapshotTitle;
    }

    public String getSnapshotBadge() {
        return snapshotBadge;
    }

    public void setSnapshotBadge(String snapshotBadge) {
        this.snapshotBadge = snapshotBadge;
    }

    public String getPrimaryFocusLabel() {
        return primaryFocusLabel;
    }

    public void setPrimaryFocusLabel(String primaryFocusLabel) {
        this.primaryFocusLabel = primaryFocusLabel;
    }

    public String getPrimaryFocusText() {
        return primaryFocusText;
    }

    public void setPrimaryFocusText(String primaryFocusText) {
        this.primaryFocusText = primaryFocusText;
    }

    public String getMetricOneValue() {
        return metricOneValue;
    }

    public void setMetricOneValue(String metricOneValue) {
        this.metricOneValue = metricOneValue;
    }

    public String getMetricOneLabel() {
        return metricOneLabel;
    }

    public void setMetricOneLabel(String metricOneLabel) {
        this.metricOneLabel = metricOneLabel;
    }

    public String getMetricTwoValue() {
        return metricTwoValue;
    }

    public void setMetricTwoValue(String metricTwoValue) {
        this.metricTwoValue = metricTwoValue;
    }

    public String getMetricTwoLabel() {
        return metricTwoLabel;
    }

    public void setMetricTwoLabel(String metricTwoLabel) {
        this.metricTwoLabel = metricTwoLabel;
    }

    public String getBuilderMindsetTitle() {
        return builderMindsetTitle;
    }

    public void setBuilderMindsetTitle(String builderMindsetTitle) {
        this.builderMindsetTitle = builderMindsetTitle;
    }

    public String getBuilderMindsetDescription() {
        return builderMindsetDescription;
    }

    public void setBuilderMindsetDescription(String builderMindsetDescription) {
        this.builderMindsetDescription = builderMindsetDescription;
    }

    public String getProjectsKicker() {
        return projectsKicker;
    }

    public void setProjectsKicker(String projectsKicker) {
        this.projectsKicker = projectsKicker;
    }

    public String getProjectsHeading() {
        return projectsHeading;
    }

    public void setProjectsHeading(String projectsHeading) {
        this.projectsHeading = projectsHeading;
    }

    public String getProjectsDescription() {
        return projectsDescription;
    }

    public void setProjectsDescription(String projectsDescription) {
        this.projectsDescription = projectsDescription;
    }

    public String getExperienceKicker() {
        return experienceKicker;
    }

    public void setExperienceKicker(String experienceKicker) {
        this.experienceKicker = experienceKicker;
    }

    public String getExperienceHeading() {
        return experienceHeading;
    }

    public void setExperienceHeading(String experienceHeading) {
        this.experienceHeading = experienceHeading;
    }

    public String getExperienceDescription() {
        return experienceDescription;
    }

    public void setExperienceDescription(String experienceDescription) {
        this.experienceDescription = experienceDescription;
    }

    public String getJobRole() {
        return jobRole;
    }

    public void setJobRole(String jobRole) {
        this.jobRole = jobRole;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getExperienceMetric() {
        return experienceMetric;
    }

    public void setExperienceMetric(String experienceMetric) {
        this.experienceMetric = experienceMetric;
    }

    public String getMentorshipTitle() {
        return mentorshipTitle;
    }

    public void setMentorshipTitle(String mentorshipTitle) {
        this.mentorshipTitle = mentorshipTitle;
    }

    public String getMentorshipDescription() {
        return mentorshipDescription;
    }

    public void setMentorshipDescription(String mentorshipDescription) {
        this.mentorshipDescription = mentorshipDescription;
    }

    public String getCurriculumTitle() {
        return curriculumTitle;
    }

    public void setCurriculumTitle(String curriculumTitle) {
        this.curriculumTitle = curriculumTitle;
    }

    public String getCurriculumDescription() {
        return curriculumDescription;
    }

    public void setCurriculumDescription(String curriculumDescription) {
        this.curriculumDescription = curriculumDescription;
    }

    public String getOutcomeTitle() {
        return outcomeTitle;
    }

    public void setOutcomeTitle(String outcomeTitle) {
        this.outcomeTitle = outcomeTitle;
    }

    public String getOutcomeDescription() {
        return outcomeDescription;
    }

    public void setOutcomeDescription(String outcomeDescription) {
        this.outcomeDescription = outcomeDescription;
    }

    public String getEducationKicker() {
        return educationKicker;
    }

    public void setEducationKicker(String educationKicker) {
        this.educationKicker = educationKicker;
    }

    public String getDegreeOne() {
        return degreeOne;
    }

    public void setDegreeOne(String degreeOne) {
        this.degreeOne = degreeOne;
    }

    public String getInstitutionOne() {
        return institutionOne;
    }

    public void setInstitutionOne(String institutionOne) {
        this.institutionOne = institutionOne;
    }

    public String getCgpaOne() {
        return cgpaOne;
    }

    public void setCgpaOne(String cgpaOne) {
        this.cgpaOne = cgpaOne;
    }

    public String getDegreeTwo() {
        return degreeTwo;
    }

    public void setDegreeTwo(String degreeTwo) {
        this.degreeTwo = degreeTwo;
    }

    public String getInstitutionTwo() {
        return institutionTwo;
    }

    public void setInstitutionTwo(String institutionTwo) {
        this.institutionTwo = institutionTwo;
    }

    public String getCgpaTwo() {
        return cgpaTwo;
    }

    public void setCgpaTwo(String cgpaTwo) {
        this.cgpaTwo = cgpaTwo;
    }

    public String getSkillsKicker() {
        return skillsKicker;
    }

    public void setSkillsKicker(String skillsKicker) {
        this.skillsKicker = skillsKicker;
    }

    public String getSkillsHeading() {
        return skillsHeading;
    }

    public void setSkillsHeading(String skillsHeading) {
        this.skillsHeading = skillsHeading;
    }

    public String getSkillsCsv() {
        return skillsCsv;
    }

    public void setSkillsCsv(String skillsCsv) {
        this.skillsCsv = skillsCsv;
    }

    public String getSkillsDescription() {
        return skillsDescription;
    }

    public void setSkillsDescription(String skillsDescription) {
        this.skillsDescription = skillsDescription;
    }

    public String getCtaKicker() {
        return ctaKicker;
    }

    public void setCtaKicker(String ctaKicker) {
        this.ctaKicker = ctaKicker;
    }

    public String getCtaHeading() {
        return ctaHeading;
    }

    public void setCtaHeading(String ctaHeading) {
        this.ctaHeading = ctaHeading;
    }

    public String getCtaDescription() {
        return ctaDescription;
    }

    public void setCtaDescription(String ctaDescription) {
        this.ctaDescription = ctaDescription;
    }

    public String getFooterText() {
        return footerText;
    }

    public void setFooterText(String footerText) {
        this.footerText = footerText;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
