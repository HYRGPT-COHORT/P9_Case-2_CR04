package com.its.project.dto;

import java.time.LocalDate;

public class ProjectDetailsDTO {

    private int projectId;
    private String projectName;
    private int projectOwnerID;
    private LocalDate startDate;
    private LocalDate endDate;

    public ProjectDetailsDTO() {
    }

    public ProjectDetailsDTO(int projectId, String projectName, int projectOwnerID, LocalDate startDate, LocalDate endDate) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.projectOwnerID = projectOwnerID;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public int getProjectOwnerID() {
        return projectOwnerID;
    }

    public void setProjectOwnerID(int projectOwnerID) {
        this.projectOwnerID = projectOwnerID;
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

    @Override
    public String toString() {
        return "ProjectDetailsDTO{" +
                "projectId=" + projectId +
                ", projectName='" + projectName + '\'' +
                ", projectOwnerID=" + projectOwnerID +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                '}';
    }
}