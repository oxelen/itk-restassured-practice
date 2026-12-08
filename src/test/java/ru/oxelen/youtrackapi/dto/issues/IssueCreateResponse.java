package ru.oxelen.youtrackapi.dto.issues;

import com.fasterxml.jackson.annotation.JsonProperty;

public record IssueCreateResponse(
        String summary,
        String description,
        String id,
        @JsonProperty("$type")
        String type
) {
    public static final String fields = "id,summary,description,type";

    public IssueCreateResponse(String summary, String description, String id) {
        this(summary, description, id, "Issue");
    }
}
