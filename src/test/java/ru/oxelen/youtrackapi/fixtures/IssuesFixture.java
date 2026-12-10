package ru.oxelen.youtrackapi.fixtures;

import org.junit.jupiter.api.AfterEach;
import ru.oxelen.youtrackapi.client.IssueClient;

import java.util.ArrayList;
import java.util.List;

public class IssuesFixture extends SpecificProjectsFixture {
    private final List<String> issuesToDelete = new ArrayList<>();

    protected final IssueClient issueClient = new IssueClient(specs);

    @AfterEach
    public void clear() {
        super.clear();
        deleteIssues();
    }

    protected void addIssueToDelete(String issueId) {
        issuesToDelete.add(issueId);
    }

    private void deleteIssues() {
        issuesToDelete.forEach(id -> issueClient.deleteIssue(id).then().log().all());
    }
}
