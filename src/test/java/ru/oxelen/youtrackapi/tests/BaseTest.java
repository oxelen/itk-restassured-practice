package ru.oxelen.youtrackapi.tests;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import ru.oxelen.youtrackapi.conf.YoutrackConfig;

public class BaseTest {
    @BeforeEach
    public void setup() {
        RestAssured.baseURI = YoutrackConfig.baseUrl;
    }
}
