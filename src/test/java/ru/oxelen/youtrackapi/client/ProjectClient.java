package ru.oxelen.youtrackapi.client;

import io.restassured.response.Response;
import ru.oxelen.youtrackapi.dto.projects.ProjectNewWithRequiredFields;
import ru.oxelen.youtrackapi.dto.projects.ProjectCreateResponse;
import ru.oxelen.youtrackapi.dto.projects.ProjectUpdateRequest;
import ru.oxelen.youtrackapi.dto.projects.ProjectUpdateResponse;
import ru.oxelen.youtrackapi.specification.Specifications;

import static io.restassured.RestAssured.given;

public class ProjectClient {
    public Response createProject(ProjectNewWithRequiredFields project) {
        return given()
                .spec(Specifications.projectsReqSpec(ProjectCreateResponse.fields))
                .body(project)
                .log().all()
                .post();
    }

    public Response deleteProject(String projectId) {
        return given()
                .spec(Specifications.projectsReqSpec(ProjectCreateResponse.fields))
                .pathParam("projectId", projectId)
                .log().all()
                .delete("/{projectId}");
    }

    public Response updateProject(String projectId, ProjectUpdateRequest project) {
        return given()
                .spec(Specifications.projectsReqSpec(ProjectUpdateResponse.fields))
                .pathParam("projectId", projectId)
                .body(project)
                .log().all()
                .post("/{projectId}");
    }

    public Response getProjectForUpdate(String projectId) {
        return given()
                .spec(Specifications.projectsReqSpec(ProjectUpdateResponse.fields))
                .pathParam("projectId", projectId)
                .log().all()
                .get("/{projectId}");
    }
}
