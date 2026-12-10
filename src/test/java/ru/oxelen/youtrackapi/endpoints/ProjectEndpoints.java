package ru.oxelen.youtrackapi.endpoints;

import static ru.oxelen.youtrackapi.endpoints.AdminEndpoints.ADMIN;

public class ProjectEndpoints {
    public static final String PATH_PARAM_PROJECT_ID = "projectId";

    public static final String PROJECTS = ADMIN + "/projects";
    public static final String PROJECT_BY_ID = PROJECTS + "/{" + PATH_PARAM_PROJECT_ID + "}";
    public static final String PROJECT_ISSUES = PROJECT_BY_ID + "/issues";
}
