package ru.oxelen.youtrackapi.dto.projects;

public record ProjectUpdateRequest(
        String name,
        String shortName,
        String description,
        String fromEmail
) {}
