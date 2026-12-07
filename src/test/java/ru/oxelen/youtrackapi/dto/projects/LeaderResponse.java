package ru.oxelen.youtrackapi.dto.projects;

import com.fasterxml.jackson.annotation.JsonProperty;

public record LeaderResponse(
        String id,
        @JsonProperty("$type")
        String type
) {
    public LeaderResponse(String id) {
        this(id, "User");
    }
}
