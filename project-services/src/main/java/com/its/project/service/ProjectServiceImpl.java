package com.its.project.service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
 
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.its.project.dto.CreateProjectDTO;
import com.its.project.dto.IssueDetailsDTO;
import com.its.project.dto.ProjectDetailsDTO;
import com.its.project.dto.ProjectUpdateDTO;
import com.its.project.entity.Project;
import com.its.project.exception.ProjectAlreadyExistsException;
import com.its.project.exception.ProjectNotFoundException;
import com.its.project.feign.IssuesFeign;
import com.its.project.repository.ProjectRepository;
@Service
public class ProjectServiceImpl implements ProjectService {
	private ProjectRepository projectRepository;
	private ModelMapper modelMapper;
	public ProjectServiceImpl(ProjectRepository projectRepository, ModelMapper modelMapper) {
		super();
		this.projectRepository = projectRepository;
		this.modelMapper=modelMapper;
	}
	@Override
	public ProjectDetailsDTO getProjectById(int projectId) throws ProjectNotFoundException {
		Optional<Project> projectOfId = projectRepository.findById(projectId);
		if (projectOfId.isPresent()) {
			Project project = projectOfId.get();
			ProjectDetailsDTO projectDetails = modelMapper.map(project, ProjectDetailsDTO.class);
			return projectDetails;
		}
		throw new ProjectNotFoundException("project not found with id: " + projectId);
	}
	@Override
	public List<ProjectDetailsDTO> getAllProjects() {
		List<Project> projects = projectRepository.findAll();
		List<ProjectDetailsDTO> allProjects = new ArrayList<>();
		for (Project project : projects) {
			ProjectDetailsDTO dto = modelMapper.map(project, ProjectDetailsDTO.class);
			allProjects.add(dto);
		}
		return allProjects;
	}
	@Override
	public List<ProjectDetailsDTO> getallProjectbyOwnerId(int projectOwnerId) {
		List<Project> projects = projectRepository.findAllByProjectOwnerID(projectOwnerId);
		List<ProjectDetailsDTO> ProjectsofOwner = new ArrayList<>();
		for (Project project : projects) {
			ProjectDetailsDTO dto = modelMapper.map(project, ProjectDetailsDTO.class);
			ProjectsofOwner.add(dto);
		}
		return ProjectsofOwner;
	}

	@Override
	public String deleteProjectById(int projectId) throws ProjectNotFoundException {
		Optional<Project> projectOfId = projectRepository.findById(projectId);
		if (projectOfId.isPresent()) {
			projectRepository.deleteById(projectId);
			return "the project with id: " + projectId + " is deleted";
		}
		throw new ProjectNotFoundException("project not found with id: " + projectId);
	}
	@Override
	public ProjectDetailsDTO addProject(CreateProjectDTO newProject) throws ProjectAlreadyExistsException {
		Optional<Project> projectOnName = projectRepository.findByProjectName(newProject.getProjectName());
		if (projectOnName.isPresent()) {
			throw new ProjectAlreadyExistsException("project already exists with name: " + newProject.getProjectName());
		}
		Project project = modelMapper.map(newProject, Project.class);

		return  modelMapper.map(projectRepository.save(project), ProjectDetailsDTO.class);
	}
	@Override
	public ProjectDetailsDTO updateProjectById(int projectId, ProjectUpdateDTO updatingDetails) throws ProjectNotFoundException {
		Optional<Project> existingProject=projectRepository.findById(projectId);
		if(existingProject.isPresent()) {
			Project project=existingProject.get();
			project.setEndDate(updatingDetails.endDate());
			project.setProjectName(updatingDetails.projectName());
			projectRepository.save(project);
			return modelMapper.map(project, ProjectDetailsDTO.class);
		}
		throw new ProjectNotFoundException("project with the given id: "+projectId+" is not found");
	}
	@Autowired
	private IssuesFeign issuesFeign;
	@Override
	public List<IssueDetailsDTO> getAllIssuesByProject(int projectId) {
		 return issuesFeign.getAllIssuesByProjectId(projectId);
	}
	@Override
	public List<IssueDetailsDTO> getAllIssuesByProjectName(String projectName) throws ProjectNotFoundException {
		Optional<Project> project=projectRepository.findByProjectName(projectName);
		if(project.isPresent()) {
			Project projectDetails=project.get();
			 return issuesFeign.getAllIssuesByProjectId(projectDetails.getProjectId());
		}
		throw new ProjectNotFoundException("project not found with give name: "+projectName);
	}

}