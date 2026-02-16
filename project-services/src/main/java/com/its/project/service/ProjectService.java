package com.its.project.service;

import java.util.List;

import com.its.project.dto.CreateProjectDTO;
import com.its.project.dto.IssueDetailsDTO;
import com.its.project.dto.ProjectDetailsDTO;
import com.its.project.dto.ProjectUpdateDTO;
import com.its.project.exception.ProjectAlreadyExistsException;
import com.its.project.exception.ProjectNotFoundException;
 
public interface ProjectService {
 
	ProjectDetailsDTO getProjectById(int projectId) throws ProjectNotFoundException;
 
	List<ProjectDetailsDTO> getAllProjects();
 
	String deleteProjectById(int projectId) throws ProjectNotFoundException;
 
	ProjectDetailsDTO addProject(CreateProjectDTO projectdetails) throws ProjectAlreadyExistsException;
 
	ProjectDetailsDTO updateProjectById(int projectId, ProjectUpdateDTO updatingDetails) throws ProjectNotFoundException;
	
	List<ProjectDetailsDTO> getallProjectbyOwnerId(int projectOwnerId);
	
	List<IssueDetailsDTO> getAllIssuesByProject(int projectId);
	 
	List<IssueDetailsDTO> getAllIssuesByProjectName(String projectName)throws ProjectNotFoundException;
 
}