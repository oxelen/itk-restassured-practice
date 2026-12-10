package ru.oxelen.youtrackapi.tests;

import ru.oxelen.youtrackapi.conf.YoutrackConfig;
import ru.oxelen.youtrackapi.specification.Specifications;

public abstract class BaseTest {
    private final String baseUrl = YoutrackConfig.baseUrl;
    private final String basePath = "/api";
    private final String token = YoutrackConfig.token;

    protected final Specifications specs = new Specifications(baseUrl, basePath, token);
}
