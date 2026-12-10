package ru.oxelen.youtrackapi.client;

import io.restassured.response.Response;
import ru.oxelen.youtrackapi.dto.issues.IssueCreateResponse;
import ru.oxelen.youtrackapi.dto.issues.IssueNew;
import ru.oxelen.youtrackapi.specification.Specifications;

import static io.restassured.RestAssured.given;
import static ru.oxelen.youtrackapi.endpoints.IssuesEndpoints.ISSUE_BY_ID;
import static ru.oxelen.youtrackapi.endpoints.IssuesEndpoints.PATH_PARAM_ISSUE_ID;
import static ru.oxelen.youtrackapi.endpoints.ProjectEndpoints.PATH_PARAM_PROJECT_ID;
import static ru.oxelen.youtrackapi.endpoints.ProjectEndpoints.PROJECT_ISSUES;

public class IssueClient extends BaseClient {
    public IssueClient(Specifications specs) {
        super(specs);
    }

    public Response createIssue(IssueNew issue, String projectId) {
        return given()
                .spec(specs.getReqSpec(IssueCreateResponse.fields))
                .pathParam(PATH_PARAM_PROJECT_ID, projectId)
                .body(issue)
                .log().all()
                .post(PROJECT_ISSUES);
    }

    public Response deleteIssue(String issueId) {
        return given()
                .spec(specs.getReqSpec())
                .pathParam(PATH_PARAM_ISSUE_ID, issueId)
                .log().all()
                .delete(ISSUE_BY_ID);
    }
}
