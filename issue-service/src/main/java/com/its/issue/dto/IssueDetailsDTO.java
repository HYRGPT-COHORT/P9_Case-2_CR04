package com.its.issue.dto;

import java.time.LocalDate;
 
import com.its.issue.entity.IssuePriority;
import com.its.issue.entity.IssueStatus;
import com.its.issue.entity.IssueType;
 
public class IssueDetailsDTO {
	private Integer issueId;
	private int assigneeId;
	private LocalDate created_On_Date;
	private LocalDate last_Updated_on;
	private int projectId;
	private String description;
	private String summary;
	private IssuePriority priority;
	private IssueStatus status;
	private int projectOwnerId;
	private String sprint;
	private String story_Point;
	private String tags;
	private IssueType type;
 
	public Integer getIssueId() {
		return issueId;
	}
 
	public void setIssueId(Integer issueId) {
		this.issueId = issueId;
	}
 
	public int getAssigneeId() {
		return assigneeId;
	}
 
	public void setAssigneeId(int assigneeId) {
		this.assigneeId = assigneeId;
	}
 
	public LocalDate getCreated_On_Date() {
		return created_On_Date;
	}
 
	public void setCreated_On_Date(LocalDate created_On_Date) {
		this.created_On_Date = created_On_Date;
	}
 
	public LocalDate getLast_Updated_on() {
		return last_Updated_on;
	}
 
	public void setLast_Updated_on(LocalDate last_Updated_on) {
		this.last_Updated_on = last_Updated_on;
	}
 
	public int getProjectId() {
		return projectId;
	}
 
	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}
 
	public String getDescription() {
		return description;
	}
 
	public void setDescription(String description) {
		this.description = description;
	}
 
	public String getSummary() {
		return summary;
	}
 
	public void setSummary(String summary) {
		this.summary = summary;
	}
 
	public IssuePriority getPriority() {
		return priority;
	}
 
	public void setPriority(IssuePriority priority) {
		this.priority = priority;
	}
 
	public IssueStatus getStatus() {
		return status;
	}
 
	public void setStatus(IssueStatus status) {
		this.status = status;
	}
 
	public int getProjectOwnerId() {
		return projectOwnerId;
	}
 
	public void setProjectOwnerId(int projectOwnerId) {
		this.projectOwnerId = projectOwnerId;
	}
 
	public String getSprint() {
		return sprint;
	}
 
	public void setSprint(String sprint) {
		this.sprint = sprint;
	}
 
	public String getStory_Point() {
		return story_Point;
	}
 
	public void setStory_Point(String story_Point) {
		this.story_Point = story_Point;
	}
 
	public String getTags() {
		return tags;
	}
 
	public void setTags(String tags) {
		this.tags = tags;
	}
 
	public IssueType getType() {
		return type;
	}
 
	public void setType(IssueType type) {
		this.type = type;
	}
}