package com.its.project.feign;

import java.util.List;
 
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
 
import com.its.project.dto.IssueDetailsDTO;
 
@FeignClient(name = "issue-service")
public interface IssuesFeign {
	@GetMapping("issues/projectid/{projectId}")
	List<IssueDetailsDTO> getAllIssuesByProjectId(@PathVariable("projectId") int projectId);
}