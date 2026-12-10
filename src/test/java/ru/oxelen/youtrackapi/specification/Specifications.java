package ru.oxelen.youtrackapi.specification;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import ru.oxelen.youtrackapi.conf.ConfigProvider;

public class Specifications {
    private final String baseUrl;
    private final String sysAdminToken;
    private final String basePath;

    public Specifications(String baseUrl, String basePath, String sysAdminToken) {
        this.baseUrl = baseUrl;
        this.basePath = basePath;
        this.sysAdminToken = sysAdminToken;
    }

    public RequestSpecification getReqSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setBasePath(basePath)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addHeader("Authorization", "Bearer " + sysAdminToken)
                .build();
    }

    public RequestSpecification getReqSpec(String fields) {
        return getReqSpec().queryParam("fields", fields);
    }
}
