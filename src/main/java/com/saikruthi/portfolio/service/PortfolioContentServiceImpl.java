package com.saikruthi.portfolio.service;

import com.saikruthi.portfolio.model.PortfolioContent;
import com.saikruthi.portfolio.repository.PortfolioContentRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PortfolioContentServiceImpl implements PortfolioContentService {

    private final PortfolioContentRepository portfolioContentRepository;
    private final String linkedInUrl;
    private final String githubUrl;

    public PortfolioContentServiceImpl(PortfolioContentRepository portfolioContentRepository,
                                       @Value("${portfolio.linkedin-url:https://www.linkedin.com/in/saikruthigorra/}") String linkedInUrl,
                                       @Value("${portfolio.github-url:https://github.com/saikruthigorra}") String githubUrl) {
        this.portfolioContentRepository = portfolioContentRepository;
        this.linkedInUrl = linkedInUrl;
        this.githubUrl = githubUrl;
    }

    @Override
    @Transactional(readOnly = true)
    public PortfolioContent getContent() {
        return portfolioContentRepository.findFirstByOrderByIdAsc()
                .orElseGet(() -> PortfolioContent.careerFocusedDefault(linkedInUrl, githubUrl));
    }

    @Override
    public PortfolioContent updateContent(PortfolioContent content) {
        normalize(content);
        return portfolioContentRepository.save(content);
    }

    private void normalize(PortfolioContent content) {
        content.setOwnerName(trim(content.getOwnerName()));
        content.setOwnerInitials(trim(content.getOwnerInitials()));
        content.setHeroBadge(trim(content.getHeroBadge()));
        content.setHeroHeading(trim(content.getHeroHeading()));
        content.setHeroDescription(trim(content.getHeroDescription()));
        content.setPrimaryButtonText(trim(content.getPrimaryButtonText()));
        content.setPrimaryButtonUrl(trim(content.getPrimaryButtonUrl()));
        content.setSecondaryButtonText(trim(content.getSecondaryButtonText()));
        content.setSecondaryButtonUrl(trim(content.getSecondaryButtonUrl()));
        content.setSkillsCsv(trim(content.getSkillsCsv()));
    }

    private String trim(String value) {
        return value == null ? null : value.trim();
    }
}
