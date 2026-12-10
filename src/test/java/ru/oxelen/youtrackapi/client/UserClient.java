package ru.oxelen.youtrackapi.client;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import ru.oxelen.youtrackapi.conf.YoutrackConfig;
import ru.oxelen.youtrackapi.dto.users.UserNew;
import ru.oxelen.youtrackapi.dto.users.UserResponse;
import ru.oxelen.youtrackapi.specification.Specifications;

import static io.restassured.RestAssured.given;
import static ru.oxelen.youtrackapi.endpoints.UsersEndpoints.*;

public class UserClient extends BaseClient {
    public UserClient(Specifications specs) {
        super(specs);
    }

    public Response createNewUser(UserNew user) {
        return given()
                .spec(specs.getReqSpec(UserResponse.fields))
                .body(user)
                .log().all()
                .post(USERS);
    }

    public Response deleteUser(String id) {
        String successorId = getUserByLogin(YoutrackConfig.adminLogin)
                .body().jsonPath().getString("id");

        return given()
                .spec(specs.getReqSpec())
                .pathParam(PATH_PARAM_USER_ID, id)
                .queryParam("successor", successorId)
                .log().all()
                .delete(USER_BY_ID);
    }

    public Response getUserByLogin(String login) {
        return given()
                .spec(specs.getReqSpec(UserResponse.fields))
                .pathParam(PATH_PARAM_LOGIN, login)
                .log().all()
                .get(USER_BY_LOGIN);
    }
}
