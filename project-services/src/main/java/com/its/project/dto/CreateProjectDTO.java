package com.its.project.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
 
public class CreateProjectDTO {
 
    @Positive(message = "projectOwnerID must be a positive integer")
    private int projectOwnerID;
 
    @NotBlank(message = "projectName is required")
    @Size(min = 3, max = 100, message = "projectName must be 3 to 100 characters")
    private String projectName;
 
    @NotNull(message = "startDate is required")
    @FutureOrPresent(message = "startDate must be today or in the future")
    private LocalDate startDate;
 
    @NotNull(message = "endDate is required")
    private LocalDate endDate;
 
    public CreateProjectDTO() { }
 
    public CreateProjectDTO(int projectOwnerID, String projectName, LocalDate startDate, LocalDate endDate) {
        this.projectOwnerID = projectOwnerID;
        this.projectName = projectName;
        this.startDate = startDate;
        this.endDate = endDate;
    }
 
    public int getProjectOwnerID() { return projectOwnerID; }
    public void setProjectOwnerID(int projectOwnerID) { this.projectOwnerID = projectOwnerID; }
 
    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }
 
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
 
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    @Schema(hidden = true)
    @JsonIgnore
    @AssertTrue(message = "endDate must be the same as or after startDate")
    public boolean isEndDateValid() {
        return startDate == null || endDate == null || !endDate.isBefore(startDate);
    }
}
