package com.saikruthi.portfolio.service;

import com.saikruthi.portfolio.exception.ExperienceNotFoundException;
import com.saikruthi.portfolio.model.Experience;
import com.saikruthi.portfolio.repository.ExperienceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ExperienceServiceImpl implements ExperienceService {

    private final ExperienceRepository experienceRepository;

    public ExperienceServiceImpl(ExperienceRepository experienceRepository) {
        this.experienceRepository = experienceRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Experience> findAllExperiences() {
        return experienceRepository.findAllByOrderByDisplayOrderAscCreatedAtDesc();
    }

    @Override
    @Transactional(readOnly = true)
    public Experience findExperienceById(Long id) {
        return experienceRepository.findById(id)
                .orElseThrow(() -> new ExperienceNotFoundException(id));
    }

    @Override
    public Experience createExperience(Experience experience) {
        normalize(experience);
        return experienceRepository.save(experience);
    }

    @Override
    public Experience updateExperience(Long id, Experience experience) {
        Experience existingExperience = findExperienceById(id);
        existingExperience.setRole(experience.getRole());
        existingExperience.setOrganization(experience.getOrganization());
        existingExperience.setLocation(experience.getLocation());
        existingExperience.setExperienceType(experience.getExperienceType());
        existingExperience.setPeriod(experience.getPeriod());
        existingExperience.setSummary(experience.getSummary());
        existingExperience.setHighlights(experience.getHighlights());
        existingExperience.setDisplayOrder(experience.getDisplayOrder());
        normalize(existingExperience);
        return experienceRepository.save(existingExperience);
    }

    @Override
    public void deleteExperience(Long id) {
        Experience existingExperience = findExperienceById(id);
        experienceRepository.delete(existingExperience);
    }

    private void normalize(Experience experience) {
        experience.setRole(trim(experience.getRole()));
        experience.setOrganization(trim(experience.getOrganization()));
        experience.setLocation(trim(experience.getLocation()));
        experience.setExperienceType(trim(experience.getExperienceType()));
        experience.setPeriod(trim(experience.getPeriod()));
        experience.setSummary(trim(experience.getSummary()));
        experience.setHighlights(trim(experience.getHighlights()));
        if (experience.getDisplayOrder() == null) {
            experience.setDisplayOrder(0);
        }
    }

    private String trim(String value) {
        return value == null ? null : value.trim();
    }
}
