package com.saikruthi.portfolio.controller;

import com.saikruthi.portfolio.model.PortfolioContent;
import com.saikruthi.portfolio.service.PortfolioContentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/content")
public class AdminContentController {

    private final PortfolioContentService portfolioContentService;

    public AdminContentController(PortfolioContentService portfolioContentService) {
        this.portfolioContentService = portfolioContentService;
    }

    @GetMapping
    public String editContent(Model model) {
        model.addAttribute("content", portfolioContentService.getContent());
        return "admin/content-form";
    }

    @PostMapping
    public String updateContent(@Valid @ModelAttribute("content") PortfolioContent content,
                                BindingResult bindingResult,
                                RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "admin/content-form";
        }

        portfolioContentService.updateContent(content);
        redirectAttributes.addFlashAttribute("successMessage", "Website content updated successfully.");
        return "redirect:/admin/content";
    }
}
