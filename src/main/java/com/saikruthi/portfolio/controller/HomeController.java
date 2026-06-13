package com.saikruthi.portfolio.controller;

import com.saikruthi.portfolio.service.ProjectService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ProjectService projectService;
    private final String linkedInUrl;
    private final String githubUrl;

    public HomeController(ProjectService projectService,
                          @Value("${portfolio.linkedin-url:https://www.linkedin.com/in/saikruthi-gorra/}") String linkedInUrl,
                          @Value("${portfolio.github-url:https://github.com/saikruthi-gorra}") String githubUrl) {
        this.projectService = projectService;
        this.linkedInUrl = linkedInUrl;
        this.githubUrl = githubUrl;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("projects", projectService.findAllProjects());
        model.addAttribute("linkedInUrl", linkedInUrl);
        model.addAttribute("githubUrl", githubUrl);
        return "index";
    }
}
