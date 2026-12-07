package ru.oxelen.youtrackapi.dto.projects;

public record ProjectNewWithRequiredFields(
        String name,
        String shortName,
        LeaderRequest leader
) {
}
