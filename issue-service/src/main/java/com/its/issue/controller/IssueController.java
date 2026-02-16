package com.its.issue.controller;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.its.issue.dto.CreateIssueDTO;
import com.its.issue.dto.IssueDetailsDTO;
import com.its.issue.entity.IssueStatus;
import com.its.issue.service.IssueService;

import jakarta.validation.Valid;
 
@RestController
@RequestMapping("/issues")
public class IssueController {
	private final IssueService issueService;
 
	public IssueController(IssueService issueService) {
		this.issueService = issueService;
	}
 
	// getIssuebyId
	@GetMapping("/{issueId}")
	public ResponseEntity<?> getIssueById(@PathVariable int issueId) {
		return ResponseEntity.ok(issueService.getIssueById(issueId));
	}
 
	// getallissues
	@GetMapping("/issues")
	public ResponseEntity<?> getAllIssues() {
		return ResponseEntity.ok(issueService.getAllIssues());
	}
 
	// addissue
	@PostMapping("/issues")
	public ResponseEntity<?> addIssue(@Valid @RequestBody CreateIssueDTO dto) {
		IssueDetailsDTO created = issueService.addIssue(dto);
 
	    Map<String, Object> body = new LinkedHashMap<>();
	    body.put("message", "issue  created  successfully");
	    body.put("data", created);
		return ResponseEntity.ok(body);
		
	}
 
	// update issue status by id
	@PatchMapping("/{issueId}/status/{status}")
	public ResponseEntity<?> updateIssueStatus(@PathVariable int issueId, @PathVariable IssueStatus status) {
		IssueDetailsDTO updatedIssue = issueService.updateIssueStatus(issueId, status);
 
	    Map<String, Object> body = new LinkedHashMap<>();
	    body.put("message", "issue  status updated  successfully");
	    body.put("data", updatedIssue);
		return ResponseEntity.ok(body);
		
	}
	
	//retrieve issues with specific projectid
	@GetMapping("/projectid/{projectId}")
	public ResponseEntity<?> getAllIssuesByProjectId(@PathVariable int projectId){
		return ResponseEntity.ok(issueService.getAllIssuesByProjectId(projectId));
	}
	
	//retrieve issues with specific asigneeid
		@GetMapping("/userid/{asigneeId}")
		public ResponseEntity<?> getAllIssuesByAsigneeId(@PathVariable int asigneeId){
			return ResponseEntity.ok(issueService.getAllIssuesByAsigneeId(asigneeId));
		}
		
		@GetMapping("/owner/{ownerId}")
		public ResponseEntity<List<IssueDetailsDTO>> getAllIssuesByOwnerId(@PathVariable int ownerId) {
		    return ResponseEntity.ok(issueService.getAllIssuesByOwnerId(ownerId));
		}

}
