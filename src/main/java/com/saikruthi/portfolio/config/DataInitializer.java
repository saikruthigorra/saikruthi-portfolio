package com.saikruthi.portfolio.config;

import com.saikruthi.portfolio.model.Experience;
import com.saikruthi.portfolio.model.PortfolioContent;
import com.saikruthi.portfolio.model.Project;
import com.saikruthi.portfolio.repository.ExperienceRepository;
import com.saikruthi.portfolio.repository.PortfolioContentRepository;
import com.saikruthi.portfolio.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProjectRepository projectRepository;
    private final ExperienceRepository experienceRepository;
    private final PortfolioContentRepository portfolioContentRepository;
    private final boolean seedEnabled;
    private final String linkedInUrl;
    private final String githubUrl;

    public DataInitializer(ProjectRepository projectRepository,
                           ExperienceRepository experienceRepository,
                           PortfolioContentRepository portfolioContentRepository,
                           @Value("${app.seed.enabled:true}") boolean seedEnabled,
                           @Value("${portfolio.linkedin-url:https://www.linkedin.com/in/saikruthigorra/}") String linkedInUrl,
                           @Value("${portfolio.github-url:https://github.com/saikruthigorra}") String githubUrl) {
        this.projectRepository = projectRepository;
        this.experienceRepository = experienceRepository;
        this.portfolioContentRepository = portfolioContentRepository;
        this.seedEnabled = seedEnabled;
        this.linkedInUrl = linkedInUrl;
        this.githubUrl = githubUrl;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (!seedEnabled) {
            return;
        }

        seedPortfolioContent();
        seedExperiences();
        seedProjects();
    }

    private void seedPortfolioContent() {
        if (portfolioContentRepository.count() > 0) {
            return;
        }

        portfolioContentRepository.save(PortfolioContent.careerFocusedDefault(linkedInUrl, githubUrl));
    }

    private void seedExperiences() {
        if (experienceRepository.count() > 0) {
            return;
        }

        experienceRepository.save(new Experience(
                "Coding Instructor",
                "Sai Saritha Computer Technology",
                "Hyderabad, Telangana",
                "Teaching Experience",
                "Current / Recent",
                "Mentored students in programming fundamentals while strengthening my own communication, debugging, and Java problem-solving skills.",
                "Mentored 30+ students in programming fundamentals, Java logic, SQL basics, and structured problem solving.\nExplained technical concepts with practical examples, exercises, and debugging steps.\nHelped learners build confidence by connecting theory with real application behavior.",
                1
        ));
    }

    private void seedProjects() {
        if (projectRepository.count() > 0) {
            return;
        }

        List<Project> starterProjects = List.of(
                new Project(
                        "Portfolio Website",
                        "Java, Spring Boot, Thymeleaf, Tailwind CSS, MySQL",
                        "A secure, database-driven personal portfolio with dynamic project management, editable website content, editable experience management, a protected admin dashboard, server-side rendering, and cloud-ready deployment assets.",
                        "https://github.com/saikruthigorra/saikruthi-portfolio",
                        1
                ),
                new Project(
                        "Fraud Detection System",
                        "Java, SQL, Machine Learning Concepts, REST APIs",
                        "A fraud-analysis solution focused on detecting suspicious transaction patterns, structuring risk signals, and presenting actionable insights for safer financial workflows.",
                        "https://github.com/saikruthigorra/fraud-detection-system",
                        2
                ),
                new Project(
                        "ChildGuard System",
                        "Java, Spring Boot, MySQL, REST APIs",
                        "A child-safety oriented system designed to support monitoring workflows, reliable data persistence, and practical alert-driven logic for guardian-focused use cases.",
                        "https://github.com/saikruthigorra/childguard-system",
                        3
                )
        );

        projectRepository.saveAll(starterProjects);
    }
}
