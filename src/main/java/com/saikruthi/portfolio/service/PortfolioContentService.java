package com.saikruthi.portfolio.service;

import com.saikruthi.portfolio.model.PortfolioContent;

public interface PortfolioContentService {

    PortfolioContent getContent();

    PortfolioContent updateContent(PortfolioContent content);
}
