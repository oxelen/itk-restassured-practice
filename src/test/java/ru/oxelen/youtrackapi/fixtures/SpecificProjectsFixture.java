package ru.oxelen.youtrackapi.fixtures;

import org.junit.jupiter.api.BeforeEach;
import ru.oxelen.youtrackapi.dto.projects.LeaderRequest;
import ru.oxelen.youtrackapi.dto.projects.ProjectNewWithRequiredFields;
import ru.oxelen.youtrackapi.fixtures.factories.ProjectFactory;

public class SpecificProjectsFixture extends ProjectsFixture {
    protected ThreadLocal<String> threadLocalProjectId = new ThreadLocal<>();

    @BeforeEach
    public void createProject() {
        ProjectNewWithRequiredFields projectNew = ProjectFactory.getRandomProjectNew(new LeaderRequest(threadLocalUserId.get()));

        String createdProjectId = projectClient.createProject(projectNew)
                .then().log().all()
                .statusCode(200)
                .extract().jsonPath().getString("id");
        threadLocalProjectId.set(createdProjectId);
        addProjectToClear(threadLocalProjectId.get());
    }
}
