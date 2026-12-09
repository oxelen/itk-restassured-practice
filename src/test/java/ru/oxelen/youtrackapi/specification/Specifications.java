package ru.oxelen.youtrackapi.specification;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import ru.oxelen.youtrackapi.conf.ConfigProvider;
import ru.oxelen.youtrackapi.conf.YoutrackConfig;

public class Specifications {
    public static final String sysAdminToken = YoutrackConfig.token;

    public static RequestSpecification getUsersReqSpec(String fields) {
        System.out.println("URL в окружении JVM = " + System.getenv("YOUTRACK_BASE_URL"));
        System.out.println("URL из конфига = " + ConfigProvider.CONFIG.getString("youtrack.baseUrl"));
        return new RequestSpecBuilder()
                .setBaseUri(ConfigProvider.CONFIG.getString("youtrack.baseUrl"))
                .setBasePath(BasePaths.usersPath)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addHeader("Authorization", "Bearer " + sysAdminToken)
                .addQueryParam("fields", fields)
                .build();
    }

    public static RequestSpecification projectsReqSpec(String fields) {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigProvider.CONFIG.getString("youtrack.baseUrl"))
                .setBasePath(BasePaths.projectsPath)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addHeader("Authorization", "Bearer " + sysAdminToken)
                .addQueryParam("fields", fields)
                .build();
    }

    public static RequestSpecification issuesReqSpec(String fields) {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigProvider.CONFIG.getString("youtrack.baseUrl"))
                .setBasePath(BasePaths.issuesPath)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addHeader("Authorization", "Bearer " + sysAdminToken)
                .addQueryParam("fields", fields)
                .build();
    }
}
