package ru.oxelen.youtrackapi.client;

import io.restassured.response.Response;
import ru.oxelen.youtrackapi.dto.issues.IssueCreateResponse;
import ru.oxelen.youtrackapi.dto.issues.IssueNew;
import ru.oxelen.youtrackapi.specification.Specifications;

import static io.restassured.RestAssured.given;

public class IssueClient {
    public Response createIssue(IssueNew issue, String projectId) {
        return given()
                .spec(Specifications.projectsReqSpec(IssueCreateResponse.fields))
                .pathParam("projectId", projectId)
                .body(issue)
                .log().all()
                .post("/{projectId}/issues");
    }

    public Response deleteIssue(String issueId) {
        return given()
                .spec(Specifications.issuesReqSpec(IssueCreateResponse.fields))
                .pathParam("issueId", issueId)
                .log().all()
                .delete("/{issueId}");
    }
}
