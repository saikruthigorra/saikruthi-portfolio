package com.saikruthi.portfolio.service;

import com.saikruthi.portfolio.model.Experience;

import java.util.List;

public interface ExperienceService {

    List<Experience> findAllExperiences();

    Experience findExperienceById(Long id);

    Experience createExperience(Experience experience);

    Experience updateExperience(Long id, Experience experience);

    void deleteExperience(Long id);
}
