package AutomationTest.mission.Api.client;

import AutomationTest.mission.Api.config.ApiConfig;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UsersClient {

    // Call one page of users
    public Response getUsersPage(int page) {
        return ApiConfig.givenBase()
                .queryParam("page", page)
                .when()
                .get("/api/users");
    }

    // Collect all user IDs from every page
    public List<Integer> getAllUserIdsAcrossPages() {
        List<Integer> allIds = new ArrayList<>();

        int page = 1;
        while (true) {
            Response response = getUsersPage(page);

            // get list of ids on this page
            List<Integer> ids = response.jsonPath().getList("data.id");
            if (ids == null || ids.isEmpty()) {
                break;
            }

            allIds.addAll(ids);

            Integer totalPages = response.jsonPath().getInt("total_pages");
            if (page >= totalPages) {
                break;
            }

            page++;
        }

        return allIds;
    }

    public Response getSingleUser(int userId) {
        return ApiConfig.givenBase()
                .when()
                .get("/api/users/" + userId)
                .then()
                .extract()
                .response();
    }


    public Response createUser(String name, String job) {

        Map<String, String> body = new HashMap<>();
        body.put("name", name);
        body.put("job", job);

        return ApiConfig.givenBase()
                .body(body)
                .when()
                .post("/api/users")
                .then()
                .extract()
                .response();
    }

    public Response login(String email, String password) {

        Map<String, String> body = new HashMap<>();
        body.put("email", email);
        body.put("password", password);

        return ApiConfig.givenBase()
                .body(body)
                .when()
                .post("/api/login")
                .then()
                .extract()
                .response();
    }

    public Response getUsersWithDelay(int delaySeconds) {
        return ApiConfig.givenBase()
                .queryParam("delay", delaySeconds)
                .when()
                .get("/api/users")
                .then()
                .extract()
                .response();
    }










}
