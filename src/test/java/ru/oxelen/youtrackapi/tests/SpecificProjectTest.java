package ru.oxelen.youtrackapi.tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import ru.oxelen.youtrackapi.dto.projects.LeaderRequest;
import ru.oxelen.youtrackapi.dto.projects.ProjectNewWithRequiredFields;
import ru.oxelen.youtrackapi.dto.projects.ProjectUpdateRequest;
import ru.oxelen.youtrackapi.dto.projects.ProjectUpdateResponse;
import ru.oxelen.youtrackapi.fixtures.ProjectsFixture;
import ru.oxelen.youtrackapi.fixtures.factories.ProjectFactory;

public class SpecificProjectTest extends ProjectsFixture {
    public static final String UPDATE_PROJECT_DATA_PATH = "/test/data/update-project-data.csv";

    @ParameterizedTest
    @CsvFileSource(resources = UPDATE_PROJECT_DATA_PATH, numLinesToSkip = 1)
    public void updateProjectData(String name, String shortName, String description, String fromEmail) {
        ProjectNewWithRequiredFields projectNew = ProjectFactory.getRandomProjectNew(new LeaderRequest(threadLocalUserId.get()));

        String createdProjectId = projectClient.createProject(projectNew)
                .then().log().all()
                .statusCode(200)
                .extract().jsonPath().getString("id");
        addProjectToClear(createdProjectId);

        ProjectUpdateRequest projectUpdateRequest = new ProjectUpdateRequest(name, shortName, description, fromEmail);
        ProjectUpdateResponse response = projectClient.updateProject(createdProjectId, projectUpdateRequest)
                .then().log().all()
                .statusCode(200)
                .extract().body().as(ProjectUpdateResponse.class);
    }
}
