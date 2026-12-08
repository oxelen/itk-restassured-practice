package ru.oxelen.youtrackapi.client;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import ru.oxelen.youtrackapi.conf.YoutrackConfig;
import ru.oxelen.youtrackapi.dto.users.UserNew;
import ru.oxelen.youtrackapi.dto.users.UserResponse;
import ru.oxelen.youtrackapi.specification.Specifications;

import static io.restassured.RestAssured.given;

public class UserClient {
    private static final RequestSpecification req = Specifications.getUsersReqSpec(UserResponse.fields);

    public Response createNewUser(UserNew user) {
        return given()
                .spec(req)
                .body(user)
                .log().all()
                .post();
    }

    public Response deleteUser(String id) {
        String successorId = getUserByLogin(YoutrackConfig.adminLogin)
                .body().jsonPath().getString("id");

        return given()
                .spec(req)
                .pathParam("userId", id)
                .queryParam("successor", successorId)
                .log().all()
                .delete("/{userId}");
    }

    public Response getUserByLogin(String login) {
        return given()
                .spec(req)
                .pathParam("login", login)
                .log().all()
                .get("/{login}");
    }
}
