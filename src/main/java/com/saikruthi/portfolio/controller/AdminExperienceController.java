package com.saikruthi.portfolio.controller;

import com.saikruthi.portfolio.model.Experience;
import com.saikruthi.portfolio.service.ExperienceService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/experiences")
public class AdminExperienceController {

    private final ExperienceService experienceService;

    public AdminExperienceController(ExperienceService experienceService) {
        this.experienceService = experienceService;
    }

    @GetMapping
    public String listExperiences(Model model) {
        model.addAttribute("experiences", experienceService.findAllExperiences());
        return "admin/experiences";
    }

    @GetMapping("/new")
    public String newExperienceForm(Model model) {
        model.addAttribute("experience", new Experience());
        model.addAttribute("formTitle", "Add Experience");
        model.addAttribute("submitLabel", "Add experience");
        return "admin/experience-form";
    }

    @PostMapping
    public String createExperience(@Valid @ModelAttribute("experience") Experience experience,
                                   BindingResult bindingResult,
                                   Model model,
                                   RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formTitle", "Add Experience");
            model.addAttribute("submitLabel", "Add experience");
            return "admin/experience-form";
        }

        experienceService.createExperience(experience);
        redirectAttributes.addFlashAttribute("successMessage", "Experience added successfully.");
        return "redirect:/admin/experiences";
    }

    @GetMapping("/{id}/edit")
    public String editExperienceForm(@PathVariable Long id, Model model) {
        model.addAttribute("experience", experienceService.findExperienceById(id));
        model.addAttribute("formTitle", "Edit Experience");
        model.addAttribute("submitLabel", "Save changes");
        return "admin/experience-form";
    }

    @PostMapping("/{id}")
    public String updateExperience(@PathVariable Long id,
                                   @Valid @ModelAttribute("experience") Experience experience,
                                   BindingResult bindingResult,
                                   Model model,
                                   RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            experience.setId(id);
            model.addAttribute("formTitle", "Edit Experience");
            model.addAttribute("submitLabel", "Save changes");
            return "admin/experience-form";
        }

        experienceService.updateExperience(id, experience);
        redirectAttributes.addFlashAttribute("successMessage", "Experience updated successfully.");
        return "redirect:/admin/experiences";
    }

    @PostMapping("/{id}/delete")
    public String deleteExperience(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        experienceService.deleteExperience(id);
        redirectAttributes.addFlashAttribute("successMessage", "Experience deleted successfully.");
        return "redirect:/admin/experiences";
    }
}
