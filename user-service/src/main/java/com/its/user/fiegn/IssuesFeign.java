package com.its.user.fiegn;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.its.user.dto.IssueDetailsDTO;
 
@FeignClient(name = "issue-service")
public interface IssuesFeign {
	@GetMapping("issues/userid/{assigneeId}")
	List<IssueDetailsDTO> getAllIssuesByAssigneeId(@PathVariable("assigneeId") int assigneeId);
	
	@GetMapping("/issues/owner/{ownerId}")
	   List<IssueDetailsDTO> getAllIssuesByOwnerId(@PathVariable int ownerId);
}
