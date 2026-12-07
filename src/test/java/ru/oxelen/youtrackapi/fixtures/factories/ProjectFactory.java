package ru.oxelen.youtrackapi.fixtures.factories;

import com.github.javafaker.Faker;
import ru.oxelen.youtrackapi.dto.projects.*;

public class ProjectFactory {
    public static ProjectNewWithRequiredFields getRandomProjectNew(LeaderRequest leader) {
        Faker f = new Faker();
        String name = f.app().name();
        String shortName = f.letterify("???", true) + f.number().randomDigit();

        return new ProjectNewWithRequiredFields(name, shortName, leader);
    }

    public static ProjectUpdateResponse getExpectedProjectUpdateResponse(
            ProjectUpdateRequest upd,
            ProjectUpdateResponse old,
            LeaderResponse leader
    ) {
        return new ProjectUpdateResponse(
                old.id(),
                upd.name() == null ? old.name() : upd.name(),
                upd.shortName() == null ? old.shortName() : upd.shortName(),
                upd.description() == null ? old.description() : upd.description(),
                upd.fromEmail() == null ? old.fromEmail() : upd.fromEmail(),
                leader
        );
    }
}
