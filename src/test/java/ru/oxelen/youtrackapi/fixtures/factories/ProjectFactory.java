package ru.oxelen.youtrackapi.fixtures.factories;

import com.github.javafaker.Faker;
import ru.oxelen.youtrackapi.dto.projects.LeaderRequest;
import ru.oxelen.youtrackapi.dto.projects.ProjectNewWithRequiredFields;

public class ProjectFactory {
    public static ProjectNewWithRequiredFields getRandomProjectNew(LeaderRequest leader) {
        Faker f = new Faker();
        String name = f.app().name();
        String shortName = name.substring(0, 3).toUpperCase() + f.number().randomDigit();

        return new ProjectNewWithRequiredFields(name, shortName, leader);
    }
}
