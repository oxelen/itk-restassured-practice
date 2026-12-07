package ru.oxelen.youtrackapi.client;

import io.restassured.response.Response;
import ru.oxelen.youtrackapi.dto.projects.ProjectNewWithRequiredFields;
import ru.oxelen.youtrackapi.dto.projects.ProjectResponse;
import ru.oxelen.youtrackapi.specification.Specifications;

import static io.restassured.RestAssured.given;

public class ProjectClient {
    public Response createProject(ProjectNewWithRequiredFields project) {
        return given()
                .spec(Specifications.projectsReqSpec(ProjectResponse.fields))
                .body(project)
                .log().all()
                .post();
    }

    public Response deleteProject(String projectId) {
        return given()
                .spec(Specifications.projectsReqSpec(ProjectResponse.fields))
                .pathParam("projectId", projectId)
                .log().all()
                .delete("/{projectId}");
    }
}
