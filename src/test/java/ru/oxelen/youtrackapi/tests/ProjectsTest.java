package ru.oxelen.youtrackapi.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import ru.oxelen.youtrackapi.dto.projects.LeaderRequest;
import ru.oxelen.youtrackapi.dto.projects.LeaderResponse;
import ru.oxelen.youtrackapi.dto.projects.ProjectCreateResponse;
import ru.oxelen.youtrackapi.dto.projects.ProjectNewWithRequiredFields;
import ru.oxelen.youtrackapi.fixtures.ProjectsFixture;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

@DisplayName("Тесты Projects")
public class ProjectsTest extends ProjectsFixture {
    public static final String CREATE_VALID_PROJECT_DATA_PATH = "/test/data/create-new-project-valid-data.csv";
    public static final String CREATE_INVALID_PROJECT_DATA_PATH = "/test/data/create-new-project-without-required-fields-data.csv";

    @BeforeEach
    public void setUp() {

    }

    @DisplayName("Создание Project только с обязательными полями")
    @ParameterizedTest(name = "{index}. Создать Project. name = {0}. shortName = {1}")
    @CsvFileSource(resources = CREATE_VALID_PROJECT_DATA_PATH, numLinesToSkip = 1)
    public void createNewProjectWithValidData(String name, String shortName) {
        ProjectNewWithRequiredFields project = new ProjectNewWithRequiredFields(
                name,
                shortName,
                new LeaderRequest(threadLocalUserId.get())
        );

        ProjectCreateResponse response = projectClient.createProject(project)
                .then().log().all()
                .statusCode(200)
                .extract().as(ProjectCreateResponse.class);
        addProjectToClear(response.id());

        ProjectCreateResponse expected = new ProjectCreateResponse(
                response.id(),
                name,
                shortName,
                new LeaderResponse(threadLocalUserId.get())
        );
        assertThat(response, equalTo(expected));
    }

    @DisplayName("Попытка создания Project с невалидными обязательными полями")
    @ParameterizedTest(name = "{index}. Создать Project. name = {0}. shortName = {1}. expected error description = {2}")
    @CsvFileSource(resources = CREATE_INVALID_PROJECT_DATA_PATH, numLinesToSkip = 1)
    public void createNewProjectWithInvalidData(String name, String shortName, String errorDescription) {
        ProjectNewWithRequiredFields project = new ProjectNewWithRequiredFields(
                name,
                shortName,
                new LeaderRequest(threadLocalUserId.get())
        );

        projectClient.createProject(project)
                .then().log().all()
                .statusCode(400)
                .body("error_description", equalTo(errorDescription));
    }
}
