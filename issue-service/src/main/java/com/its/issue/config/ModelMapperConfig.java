package com.its.issue.config;

import com.its.issue.dto.CreateIssueDTO;
import com.its.issue.entity.Issue;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class ModelMapperConfig {

  @Bean
  @Primary
  public ModelMapper modelMapper() {
    ModelMapper mm = new ModelMapper();

    mm.getConfiguration()
        .setMatchingStrategy(MatchingStrategies.STRICT)
        .setSkipNullEnabled(true)
        .setAmbiguityIgnored(true);

    // Option A: explicitly skip mapping to Issue.issueId
    mm.typeMap(CreateIssueDTO.class, Issue.class)
        .addMappings(m -> m.skip(Issue::setIssueId));

    return mm;
  }
}
