package com.saikruthi.portfolio.service;

import com.saikruthi.portfolio.exception.ProjectNotFoundException;
import com.saikruthi.portfolio.model.Project;
import com.saikruthi.portfolio.repository.ProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Project> findAllProjects() {
        return projectRepository.findAllByOrderByDisplayOrderAscCreatedAtDesc();
    }

    @Override
    @Transactional(readOnly = true)
    public Project findProjectById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new ProjectNotFoundException(id));
    }

    @Override
    public Project createProject(Project project) {
        normalize(project);
        return projectRepository.save(project);
    }

    @Override
    public Project updateProject(Long id, Project project) {
        Project existingProject = findProjectById(id);
        existingProject.setTitle(project.getTitle());
        existingProject.setTechStack(project.getTechStack());
        existingProject.setDescription(project.getDescription());
        existingProject.setGithubLink(project.getGithubLink());
        existingProject.setDisplayOrder(project.getDisplayOrder());
        normalize(existingProject);
        return projectRepository.save(existingProject);
    }

    @Override
    public void deleteProject(Long id) {
        Project existingProject = findProjectById(id);
        projectRepository.delete(existingProject);
    }

    private void normalize(Project project) {
        project.setTitle(trim(project.getTitle()));
        project.setTechStack(trim(project.getTechStack()));
        project.setDescription(trim(project.getDescription()));
        project.setGithubLink(trim(project.getGithubLink()));
        if (project.getDisplayOrder() == null) {
            project.setDisplayOrder(0);
        }
    }

    private String trim(String value) {
        return value == null ? null : value.trim();
    }
}
