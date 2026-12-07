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
    protected ThreadLocal<String> threadLocalUserId = new ThreadLocal<>();

    private final List<String> projectsToClear = new ArrayList<>();

    protected final ProjectClient projectClient = new ProjectClient();
    protected final UserClient userClient = new UserClient();

    @BeforeEach
    public void createUser() {
        threadLocalUserId.set(tryToCreateRandomUser(5));
    }

    @AfterEach
    public void clear() {
        userClient.deleteUser(threadLocalUserId.get()).then().log().all().statusCode(200);
        deleteProjects();
    }

    protected boolean addProjectToClear(String projectId) {
        return projectsToClear.add(projectId);
    }

    private void deleteProjects() {
        projectsToClear
                .forEach(p -> projectClient.deleteProject(p).then().log().all().statusCode(200));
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
