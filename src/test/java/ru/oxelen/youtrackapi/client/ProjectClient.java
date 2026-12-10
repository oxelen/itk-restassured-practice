package ru.oxelen.youtrackapi.client;

import io.restassured.response.Response;
import ru.oxelen.youtrackapi.dto.projects.ProjectCreateResponse;
import ru.oxelen.youtrackapi.dto.projects.ProjectNewWithRequiredFields;
import ru.oxelen.youtrackapi.dto.projects.ProjectUpdateRequest;
import ru.oxelen.youtrackapi.dto.projects.ProjectUpdateResponse;
import ru.oxelen.youtrackapi.specification.Specifications;

import static io.restassured.RestAssured.given;
import static ru.oxelen.youtrackapi.endpoints.ProjectEndpoints.*;

public class ProjectClient extends BaseClient {
    public ProjectClient(Specifications specs) {
        super(specs);
    }

    public Response createProject(ProjectNewWithRequiredFields project) {
        return given()
                .spec(specs.getReqSpec(ProjectCreateResponse.fields))
                .body(project)
                .log().all()
                .post(PROJECTS);
    }

    public Response deleteProject(String projectId) {
        return given()
                .spec(specs.getReqSpec())
                .pathParam(PATH_PARAM_PROJECT_ID, projectId)
                .log().all()
                .delete(PROJECT_BY_ID);
    }

    public Response updateProject(String projectId, ProjectUpdateRequest project) {
        return given()
                .spec(specs.getReqSpec(ProjectUpdateResponse.fields))
                .pathParam(PATH_PARAM_PROJECT_ID, projectId)
                .body(project)
                .log().all()
                .post(PROJECT_BY_ID);
    }

    public Response getProjectForUpdate(String projectId) {
        return given()
                .spec(specs.getReqSpec(ProjectUpdateResponse.fields))
                .pathParam(PATH_PARAM_PROJECT_ID, projectId)
                .log().all()
                .get(PROJECT_BY_ID);
    }
}
