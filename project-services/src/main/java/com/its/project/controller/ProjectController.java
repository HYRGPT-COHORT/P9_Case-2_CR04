package com.its.project.controller;
 
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.its.project.dto.CreateProjectDTO;
import com.its.project.dto.ProjectDetailsDTO;
import com.its.project.dto.ProjectUpdateDTO;
import com.its.project.exception.ProjectAlreadyExistsException;
import com.its.project.exception.ProjectNotFoundException;
import com.its.project.service.ProjectService;

import jakarta.validation.Valid;
 
@RestController
@RequestMapping("/projects")
public class ProjectController {
	private ProjectService projectService;
 
	public ProjectController(ProjectService projectService) {
		super();
		this.projectService = projectService;
	}
	//1 get project by id
	@GetMapping("/{projectId}")
	public ResponseEntity<?> getProjectById(@PathVariable int projectId)throws ProjectNotFoundException{
		return ResponseEntity.ok(projectService.getProjectById(projectId));
	}
	
	//2 get all projects
	@GetMapping("/projects")
	public ResponseEntity<?> getallProject(){
		return ResponseEntity.ok(projectService.getAllProjects());
	}
	
	//3 delete project by id
	@DeleteMapping("/{projectId}")
	public ResponseEntity<?> deleteProjectById(@PathVariable int projectId)throws ProjectNotFoundException{
		return ResponseEntity.ok(projectService.deleteProjectById(projectId));
	}
	
	//4 create project
	@PostMapping("/project")
	public ResponseEntity<?> addProject(@Valid @RequestBody CreateProjectDTO projectdetails)throws ProjectAlreadyExistsException{
		 ProjectDetailsDTO created = projectService.addProject(projectdetails);
 
		    Map<String, Object> body = new LinkedHashMap<>();
		    body.put("message", "Project added successfully");
		    body.put("data", created);
		return ResponseEntity.ok(body);
	}
	
	//5 update project
	@PutMapping("/{projectId}")
	public ResponseEntity<?> updateProjectById(@PathVariable int projectId,@RequestBody ProjectUpdateDTO updatingDetails)throws ProjectNotFoundException{
		
		ProjectDetailsDTO updated = projectService.updateProjectById(projectId,updatingDetails);
 
	    Map<String, Object> body = new LinkedHashMap<>();
	    body.put("message", "Project details updated successfully");
	    body.put("data", updated);
		return ResponseEntity.ok(body);
	}
	
	//6.to get projects of by ownerid
	@GetMapping("/owner/{projectOwnerId}")
	public ResponseEntity<?> getallProjectbyOwnerId(@PathVariable int projectOwnerId){
		return ResponseEntity.ok(projectService.getallProjectbyOwnerId(projectOwnerId));
	}
	
	@GetMapping("/issues/id/{projectId}")
	public ResponseEntity<?> getAllIssuesByProject(@PathVariable int projectId){
		return ResponseEntity.ok(projectService.getAllIssuesByProject(projectId));
	}
	
	@GetMapping("/issues/projectname/{projectName}")
	public ResponseEntity<?> getAllIssuesByProjectName(@PathVariable String projectName)throws ProjectNotFoundException{
		return ResponseEntity.ok(projectService.getAllIssuesByProjectName(projectName));
	}
	
 
}