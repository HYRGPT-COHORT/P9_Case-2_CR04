package com.its.issue.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.its.issue.dto.CreateIssueDTO;
import com.its.issue.dto.IssueDetailsDTO;
import com.its.issue.entity.Issue;
import com.its.issue.entity.IssueStatus;
import com.its.issue.exception.IssueNotFoundException;
import com.its.issue.repository.IssueRepository;

@Service
public class IssueServiceImpl implements IssueService {

 private final IssueRepository issueRepository;
 private final ModelMapper modelMapper;

 public IssueServiceImpl(IssueRepository issueRepository,ModelMapper modelMapper ) {
     this.issueRepository = issueRepository;
	 this.modelMapper = modelMapper;
 }

 @Override
	public IssueDetailsDTO getIssueById(int issueId) throws IssueNotFoundException {
		Optional<Issue> optional = issueRepository.findById(issueId);

		if (optional.isPresent()) {
			Issue issue = optional.get();
			return  modelMapper.map(issue,IssueDetailsDTO.class);
		} else {
			throw new IssueNotFoundException("Issue not found: " + issueId);
		}
	}

 @Override
 public List<IssueDetailsDTO> getAllIssues() {
		List<Issue> issues = issueRepository.findAll();

		java.util.List<IssueDetailsDTO> allIssues = new java.util.ArrayList<>();
		for (Issue issue : issues) {
			if (issue != null) {
				allIssues.add(modelMapper.map(issue,IssueDetailsDTO.class));
			}
		}
		return allIssues;
	}

 @Override
 public IssueDetailsDTO addIssue(CreateIssueDTO dto) {
     Issue issue = modelMapper.map(dto,Issue.class);

     issue.setCreated_On_Date(LocalDate.now());
     issue.setLast_Updated_on(LocalDate.now());

     Issue saved = issueRepository.save(issue);

     return modelMapper.map(saved, IssueDetailsDTO.class);
    
 }

 @Override
	public IssueDetailsDTO updateIssueStatus(int issueId, IssueStatus status) throws IssueNotFoundException {
		Optional<Issue> availableIssue = issueRepository.findById(issueId);
		if(availableIssue.isPresent()) {
			Issue issue=availableIssue.get();
			issue.setStatus(status);
			issue.setLast_Updated_on(LocalDate.now());
			return modelMapper.map(issue,IssueDetailsDTO.class);
		}
			throw new IssueNotFoundException("Issue not found: " + issueId);
 
		
	}

 @Override
	public List<IssueDetailsDTO> getAllIssuesByProjectId(int projectId) {
	 
		List<Issue> issuesOfProjectId = issueRepository.findAllByProjectId(projectId);

		java.util.List<IssueDetailsDTO> allIssuesOfProjectId = new java.util.ArrayList<>();
		for (Issue issue : issuesOfProjectId) {
			if (issue != null) {
				allIssuesOfProjectId.add(modelMapper.map(issue,IssueDetailsDTO.class));
			}
		}
		return allIssuesOfProjectId;
	}

 @Override
 public List<IssueDetailsDTO> getAllIssuesByAsigneeId(int asigneeId) {
	 
		List<Issue> issuesOfProjectId = issueRepository.findAllByAssigneeId(asigneeId);

		java.util.List<IssueDetailsDTO> allIssuesOfAsigneeId = new java.util.ArrayList<>();
		for (Issue issue : issuesOfProjectId) {
			if (issue != null) {
				allIssuesOfAsigneeId.add(modelMapper.map(issue,IssueDetailsDTO.class));
			}
		}
		return allIssuesOfAsigneeId;
	}
 
@Override
	public List<IssueDetailsDTO> getAllIssuesByOwnerId(int ownerId) {
		List<Issue> issuesOfProjectOwnerId = issueRepository.findByProjectOwnerId(ownerId);
 
		List<IssueDetailsDTO> allIssuesOfOwnerId = new ArrayList<>();
		for (Issue issue : issuesOfProjectOwnerId) {
			if (issue != null) {
				allIssuesOfOwnerId.add(modelMapper.map(issue, IssueDetailsDTO.class));
			}
		}
		return allIssuesOfOwnerId;
	}

}
