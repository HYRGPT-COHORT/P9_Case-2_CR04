package com.its.issue.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
 
@Entity
public class Issue {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int issueId;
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
	public int getIssueId() {
		return issueId;
	}
	public void setIssueId(int issueId) {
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
	@Override
	public String toString() {
		return "Issue [issueId=" + issueId + ", assigneeId=" + assigneeId + ", created_On_Date=" + created_On_Date
				+ ", last_Updated_on=" + last_Updated_on + ", projectId=" + projectId + ", description=" + description
				+ ", summary=" + summary + ", priority=" + priority + ", status=" + status + ", projectOwnerId="
				+ projectOwnerId + ", sprint=" + sprint + ", story_Point=" + story_Point + ", tags=" + tags + ", type="
				+ type + "]";
	}
	public Issue(int issueId, int assigneeId, LocalDate created_On_Date, LocalDate last_Updated_on, int projectId,
			String description, String summary, IssuePriority priority, IssueStatus status, int projectOwnerId,
			String sprint, String story_Point, String tags, IssueType type) {
		super();
		this.issueId = issueId;
		this.assigneeId = assigneeId;
		this.created_On_Date = created_On_Date;
		this.last_Updated_on = last_Updated_on;
		this.projectId = projectId;
		this.description = description;
		this.summary = summary;
		this.priority = priority;
		this.status = status;
		this.projectOwnerId = projectOwnerId;
		this.sprint = sprint;
		this.story_Point = story_Point;
		this.tags = tags;
		this.type = type;
	}
	public Issue() {
		super();
	}

 
}