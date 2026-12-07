package ru.oxelen.youtrackapi.dto.projects;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ProjectUpdateResponse(
        String id,
        String name,
        String shortName,
        String description,
        String fromEmail,
        LeaderResponse leader,
        @JsonProperty("$type")
        String type
) {
    public static String fields = "id,name,shortName,description,fromEmail,leader(id)";

    public ProjectUpdateResponse(
            String id,
            String name,
            String shortName,
            String description,
            String fromEmail,
            LeaderResponse leader
    ) {
        this(id, name, shortName, description, fromEmail, leader, "Project");
    }
}
