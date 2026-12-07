package ru.oxelen.youtrackapi.dto.users;

import com.fasterxml.jackson.annotation.JsonProperty;

public record UserResponse(
        String name,
        String login,
        String id,
        @JsonProperty("$type")
        String type
) {
    public static String fields = "id,name,login";

    public UserResponse(String name, String login, String id) {
        this(name, login, id, "User");
    }
}
