package com.its.issue.service;
import java.util.List;
 
import com.its.issue.dto.CreateIssueDTO;
import com.its.issue.dto.IssueDetailsDTO;
import com.its.issue.entity.IssueStatus;
import com.its.issue.exception.IssueNotFoundException;
 
public interface IssueService {
	IssueDetailsDTO getIssueById(int issueId) throws IssueNotFoundException;
 
	List<IssueDetailsDTO> getAllIssues();
 
	IssueDetailsDTO addIssue(CreateIssueDTO dto);
 
	IssueDetailsDTO updateIssueStatus(int issueId, IssueStatus status) throws IssueNotFoundException;
 
	List<IssueDetailsDTO> getAllIssuesByProjectId(int projectId);
 
	List<IssueDetailsDTO> getAllIssuesByAsigneeId(int projectId);
	
	List<IssueDetailsDTO> getAllIssuesByOwnerId(int ownerId);
}