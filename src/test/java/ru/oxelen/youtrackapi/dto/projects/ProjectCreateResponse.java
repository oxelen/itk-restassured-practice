package ru.oxelen.youtrackapi.dto.projects;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ProjectCreateResponse(
        String id,
        String name,
        String shortName,
        LeaderResponse leader,
        @JsonProperty("$type")
        String type
) {
    public static String fields = "id,name,shortName,leader(id)";

    public ProjectCreateResponse(String id, String name, String shortName, LeaderResponse leader) {
        this(id, name, shortName, leader, "Project");
    }
}
