package ru.oxelen.youtrackapi.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import ru.oxelen.youtrackapi.dto.projects.LeaderResponse;
import ru.oxelen.youtrackapi.dto.projects.ProjectUpdateRequest;
import ru.oxelen.youtrackapi.dto.projects.ProjectUpdateResponse;
import ru.oxelen.youtrackapi.fixtures.SpecificProjectsFixture;
import ru.oxelen.youtrackapi.fixtures.factories.ProjectFactory;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

@DisplayName("Тесты Specific Project")
public class SpecificProjectTest extends SpecificProjectsFixture {
    public static final String UPDATE_PROJECT_DATA_PATH = "/test/data/update-project-data.csv";

    @DisplayName("Обновление Project")
    @ParameterizedTest(name = "{index}. Обновление полей Project. name = {0}. shortName = {1}. description = {2}. fromEmail = {3}")
    @CsvFileSource(resources = UPDATE_PROJECT_DATA_PATH, numLinesToSkip = 1)
    public void updateProjectData(String name, String shortName, String description, String fromEmail) {
        String createdProjectId = threadLocalProjectId.get();

        ProjectUpdateResponse old = projectClient.getProjectForUpdate(createdProjectId)
                .then().log().all()
                .extract().body().as(ProjectUpdateResponse.class);

        ProjectUpdateRequest projectUpdateRequest = new ProjectUpdateRequest(name, shortName, description, fromEmail);
        ProjectUpdateResponse response = projectClient.updateProject(createdProjectId, projectUpdateRequest)
                .then().log().all()
                .statusCode(200)
                .extract().body().as(ProjectUpdateResponse.class);

        ProjectUpdateResponse expected = ProjectFactory.getExpectedProjectUpdateResponse(
                projectUpdateRequest,
                old,
                new LeaderResponse(threadLocalUserId.get())
        );

        assertThat(expected, equalTo(response));
    }
}
