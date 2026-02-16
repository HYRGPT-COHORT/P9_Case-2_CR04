
package com.its.user.dto;

import java.time.LocalDate;

public record IssueDetailsDTO(
        int issueId,
        int assigneeId,
        LocalDate created_On_Date,
        LocalDate last_Updated_on,
        int projectId,
        String description,
        String summary,
        String priority,
        String status,
        int projectOwnerId,
        String sprint,
        String story_Point,
        String tags,
        String type
) {}
