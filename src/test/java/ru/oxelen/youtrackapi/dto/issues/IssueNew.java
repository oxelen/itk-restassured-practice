package ru.oxelen.youtrackapi.dto.issues;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record IssueNew(
        String summary,
        String description
) {
}
