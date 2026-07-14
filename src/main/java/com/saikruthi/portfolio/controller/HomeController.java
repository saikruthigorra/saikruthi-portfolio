package com.saikruthi.portfolio.controller;

import com.saikruthi.portfolio.model.PortfolioContent;
import com.saikruthi.portfolio.service.ExperienceService;
import com.saikruthi.portfolio.service.PortfolioContentService;
import com.saikruthi.portfolio.service.ProjectService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ProjectService projectService;
    private final ExperienceService experienceService;
    private final PortfolioContentService portfolioContentService;

    public HomeController(ProjectService projectService,
                          ExperienceService experienceService,
                          PortfolioContentService portfolioContentService) {
        this.projectService = projectService;
        this.experienceService = experienceService;
        this.portfolioContentService = portfolioContentService;
    }

    @GetMapping("/")
    public String index(Model model) {
        PortfolioContent content = portfolioContentService.getContent();
        model.addAttribute("projects", projectService.findAllProjects());
        model.addAttribute("experiences", experienceService.findAllExperiences());
        model.addAttribute("content", content);
        model.addAttribute("skills", content.getSkillsList());
        return "index";
    }
}
