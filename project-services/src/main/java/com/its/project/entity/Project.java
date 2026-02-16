package com.its.project.entity;
import jakarta.persistence.*;
import java.time.LocalDate;
 
@Entity
public class Project {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int projectId;
    
	private String projectName;
 
    
    private int projectOwnerID;
 
    
    private LocalDate startDate;
 
   
    private LocalDate endDate;
 
    
    public Project() {
		super();
		
	}
 
 
	public Project(String projectName, int projectOwnerID, LocalDate startDate,
			LocalDate endDate) {
		super();
		this.projectName = projectName;
		this.projectOwnerID = projectOwnerID;
		this.startDate = startDate;
		this.endDate = endDate;
	}
 
 
	@Override
	public String toString() {
		return "Project [projectName=" + projectName + ", projectOwnerId=" + projectOwnerID
				+ ", startDate=" + startDate + ", endDate=" + endDate + "]";
	}
 
 
	public Integer getProjectId() {
		return projectId;
	}
 
 
 
	public String getProjectName() {
		return projectName;
	}
 
 
	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}
 
 
	public Integer getProjectOwnerId() {
		return projectOwnerID;
	}
 
 
	public void setProjectOwnerId(Integer projectOwner) {
		this.projectOwnerID = projectOwner;
	}
 
 
	public LocalDate getStartDate() {
		return startDate;
	}
 
 
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
 
 
	public LocalDate getEndDate() {
		return endDate;
	}
 
 
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
 
 

}
 
 