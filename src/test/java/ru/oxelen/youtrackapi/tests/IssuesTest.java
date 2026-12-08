package ru.oxelen.youtrackapi.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import ru.oxelen.youtrackapi.dto.issues.IssueCreateResponse;
import ru.oxelen.youtrackapi.dto.issues.IssueNew;
import ru.oxelen.youtrackapi.fixtures.IssuesFixture;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

@DisplayName("Тесты Issue")
public class IssuesTest extends IssuesFixture {
    public static final String VALID_ISSUE_DATA_PATH = "/test/data/valid-issue-data.csv";
    public static final String INVALID_ISSUE_DATA_PATH = "/test/data/invalid-issue-data.csv";

    @DisplayName("Создание Issue с валидными полями")
    @ParameterizedTest(name = "{index}. Создание Issue. summary = {0}. description = {1}")
    @CsvFileSource(resources = VALID_ISSUE_DATA_PATH, numLinesToSkip = 1)
    public void createIssueTest(String summary, String description) {
        IssueNew issue = new IssueNew(summary, description);

        IssueCreateResponse response = issueClient.createIssue(issue, threadLocalProjectId.get())
                .then().log().all()
                .statusCode(200)
                .extract().body().as(IssueCreateResponse.class);
        addIssueToDelete(response.id());

        IssueCreateResponse expected = new IssueCreateResponse(summary, description, response.id());

        assertThat(expected, equalTo(response));
    }

    @DisplayName("Попытка создать Issue с невалидными полями")
    @ParameterizedTest(name = "{index}. Попытка создать Issue. summary = {0}. description = {1}. expected message = {2}")
    @CsvFileSource(resources = INVALID_ISSUE_DATA_PATH, numLinesToSkip = 1)
    public void createIssueWithInvalidDataTest(String summary, String description, String expectedMessage) {
        IssueNew issue = new IssueNew(summary, description);

        issueClient.createIssue(issue, threadLocalProjectId.get())
                .then().log().all()
                .statusCode(400)
                .body("error_description", equalTo(expectedMessage));
    }
}
