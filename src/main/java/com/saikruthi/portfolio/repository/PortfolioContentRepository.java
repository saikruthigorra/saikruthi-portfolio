package com.saikruthi.portfolio.repository;

import com.saikruthi.portfolio.model.PortfolioContent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PortfolioContentRepository extends JpaRepository<PortfolioContent, Long> {

    Optional<PortfolioContent> findFirstByOrderByIdAsc();
}
