package ru.oxelen.youtrackapi.fixtures;

import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import ru.oxelen.youtrackapi.client.ProjectClient;
import ru.oxelen.youtrackapi.client.UserClient;
import ru.oxelen.youtrackapi.fixtures.factories.UserFactory;
import ru.oxelen.youtrackapi.tests.BaseTest;

import java.util.ArrayList;
import java.util.List;

public class ProjectsFixture extends BaseTest {
    protected String userId;

    private final List<String> projectsToClear = new ArrayList<>();
    private final List<String> usersToClear = new ArrayList<>();

    protected final ProjectClient projectClient = new ProjectClient(specs);
    protected final UserClient userClient = new UserClient(specs);

    @BeforeEach
    public void setup() {
        userId = tryToCreateRandomUser(5);
        usersToClear.add(userId);
    }

    @AfterEach
    public void clear() {
        usersToClear.forEach(id -> userClient.deleteUser(id).then().log().all().statusCode(200));
        deleteProjects();
    }

    protected void addProjectToClear(String projectId) {
        projectsToClear.add(projectId);
    }

    private void deleteProjects() {
        projectsToClear
                .forEach(p -> projectClient.deleteProject(p).then().log().all());
    }

    private String tryToCreateRandomUser(int repeatCnt) {
        Response response = userClient.createNewUser(UserFactory.getRandomUserNew());

        if (response.getStatusCode() == 400) {
            String description = response.getBody().jsonPath().getString("error_description");

            if (repeatCnt > 0 && description.startsWith("User is not unique")) {
                return tryToCreateRandomUser(repeatCnt - 1);
            } else {
                throw new RuntimeException(description);
            }
        }

        return response.then().log().all().statusCode(200).extract().jsonPath().getString("id");
    }
}
