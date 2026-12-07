package ru.oxelen.youtrackapi.fixtures.factories;

import com.github.javafaker.Faker;
import ru.oxelen.youtrackapi.dto.users.UserNew;

public class UserFactory {
    public static UserNew getDefaultUserNew() {
        return new UserNew("test User", "test password");
    }

    public static UserNew getRandomUserNew() {
        Faker faker = new Faker();

        return new UserNew(
                faker.name().username(),
                faker.internet().password()
        );
    }
}
