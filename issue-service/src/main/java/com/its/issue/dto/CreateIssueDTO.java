package com.its.issue.dto;
import com.its.issue.entity.IssuePriority;
import com.its.issue.entity.IssueStatus;
import com.its.issue.entity.IssueType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
 
public class CreateIssueDTO {
 
    @Positive(message = "assigneeId must be > 0")
    private int assigneeId;
 
    @Positive(message = "projectId must be > 0")
    private int projectId;
 
    @NotBlank(message = "description is required")
    @Size(max = 2000, message = "description must be <= 2000 characters")
    private String description;
 
    @NotBlank(message = "summary is required")
    @Size(max = 255, message = "summary must be <= 255 characters")
    private String summary;
 
    @NotNull(message = "priority is required")
    private IssuePriority priority;
 
    @NotNull(message = "status is required")
    private IssueStatus status;
 
    @Positive(message = "projectOwnerId must be > 0")
    private int projectOwnerId;
 
    @Size(max = 50, message = "sprint must be <= 50 characters")
    private String sprint;
 
    @Size(max = 10, message = "story_Point must be <= 10 characters")
    @Pattern(regexp = "^\\d+$", message = "story_Point must be a whole number")
    private String story_Point;
 
    @Size(max = 255, message = "tags must be <= 255 characters")
    private String tags;
 
    @NotNull(message = "type is required")
    private IssueType type;
 
    public CreateIssueDTO() {
    }
 
    public CreateIssueDTO(int assigneeId, int projectId, String description, String summary,
                          IssuePriority priority, IssueStatus status, int projectOwnerId,
                          String sprint, String story_Point, String tags, IssueType type) {
        this.assigneeId = assigneeId;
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
 
    public int getAssigneeId() {
        return assigneeId;
    }
 
    public void setAssigneeId(int assigneeId) {
        this.assigneeId = assigneeId;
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
