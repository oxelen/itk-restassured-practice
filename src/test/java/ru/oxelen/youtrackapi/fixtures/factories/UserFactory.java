package ru.oxelen.youtrackapi.fixtures.factories;

import com.github.javafaker.Faker;
import ru.oxelen.youtrackapi.dto.users.UserNew;

public class UserFactory {
    public static UserNew getRandomUserNew() {
        Faker f = new Faker();

        return new UserNew(
                f.name().username(),
                f.internet().password()
        );
    }
}
