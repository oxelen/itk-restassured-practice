package ru.oxelen.youtrackapi.tests;

import org.junit.jupiter.api.Test;
import ru.oxelen.youtrackapi.dto.projects.LeaderRequest;
import ru.oxelen.youtrackapi.dto.projects.LeaderResponse;
import ru.oxelen.youtrackapi.dto.projects.ProjectNewWithRequiredFields;
import ru.oxelen.youtrackapi.dto.projects.ProjectResponse;
import ru.oxelen.youtrackapi.fixtures.ProjectsFixture;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;


public class ProjectsTest extends ProjectsFixture {
    @Test
    public void createNewProjectWithValidData() {
        String name = "test Name of New Project";
        String shortName = "tnofnp";

        ProjectNewWithRequiredFields project = new ProjectNewWithRequiredFields(
                name,
                shortName,
                new LeaderRequest(threadLocalUserId.get())
        );

        ProjectResponse response = projectClient.createProject(project)
                .then().log().all()
                .statusCode(200)
                .extract().as(ProjectResponse.class);

        ProjectResponse expected = new ProjectResponse(
                response.id(),
                name,
                shortName,
                new LeaderResponse(threadLocalUserId.get())
        );
        assertThat(response, equalTo(expected));

        addProjectToClear(response.id());
    }
}
