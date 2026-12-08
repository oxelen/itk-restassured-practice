package ru.oxelen.youtrackapi.dto.projects;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ProjectUpdateRequest(
        String name,
        String shortName,
        String description,
        String fromEmail
) {
}
