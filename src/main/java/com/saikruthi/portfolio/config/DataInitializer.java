package com.saikruthi.portfolio.config;

import com.saikruthi.portfolio.model.Project;
import com.saikruthi.portfolio.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProjectRepository projectRepository;
    private final boolean seedEnabled;

    public DataInitializer(ProjectRepository projectRepository,
                           @Value("${app.seed.enabled:true}") boolean seedEnabled) {
        this.projectRepository = projectRepository;
        this.seedEnabled = seedEnabled;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (!seedEnabled || projectRepository.count() > 0) {
            return;
        }

        List<Project> starterProjects = List.of(
                new Project(
                        "Portfolio Website",
                        "Java, Spring Boot, Thymeleaf, Tailwind CSS, MySQL",
                        "A secure, database-driven personal portfolio with dynamic project management, a protected admin dashboard, server-side rendering, and cloud-ready deployment assets.",
                        "https://github.com/saikruthi-gorra/portfolio-website",
                        1
                ),
                new Project(
                        "Fraud Detection System",
                        "Java, SQL, Machine Learning Concepts, REST APIs",
                        "A fraud-analysis solution focused on detecting suspicious transaction patterns, structuring risk signals, and presenting actionable insights for safer financial workflows.",
                        "https://github.com/saikruthi-gorra/fraud-detection-system",
                        2
                ),
                new Project(
                        "ChildGuard System",
                        "Java, Spring Boot, MySQL, REST APIs",
                        "A child-safety oriented system designed to support monitoring workflows, reliable data persistence, and practical alert-driven logic for guardian-focused use cases.",
                        "https://github.com/saikruthi-gorra/childguard-system",
                        3
                )
        );

        projectRepository.saveAll(starterProjects);
    }
}
