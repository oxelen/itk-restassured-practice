package ru.oxelen.youtrackapi.endpoints;

public class UsersEndpoints {
    public static final String  PATH_PARAM_USER_ID = "userId";
    public static final String PATH_PARAM_LOGIN = "login";

    public static final String USERS = "/users";
    public static final String USER_BY_ID = USERS + "/{" +  PATH_PARAM_USER_ID + "}";
    public static final String USER_BY_LOGIN = USERS + "/{" + PATH_PARAM_LOGIN + "}";
}
