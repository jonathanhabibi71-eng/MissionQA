package AutomationTest.mission.Api.steps;

import AutomationTest.mission.Api.client.UsersClient;
import AutomationTest.mission.Api.context.ApiContext;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import org.testng.Assert;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class UsersSteps {

    private final ApiContext context;
    private final UsersClient usersClient;

    // Zero-arg constructor so Cucumber is happy
    public UsersSteps() {
        this.context = new ApiContext();
        this.usersClient = new UsersClient();
    }

    @Given("I get the default list of users for on {int}st page")
    public void i_get_the_default_list_of_users_for_on_1st_page(int page) {
        Response response = usersClient.getUsersPage(page);
        context.setLastResponse(response);
    }

    @When("I get the list of all users within every page")
    public void i_get_the_list_of_all_users_within_every_page() {
        List<Integer> allIds = usersClient.getAllUserIdsAcrossPages();
        context.setAllUserIds(allIds);
    }

    @Then("I should see total users count equals the number of user ids")
    public void i_should_see_total_users_count_equals_the_number_of_user_ids() {
        Response response = context.getLastResponse();

        int total = response.jsonPath().getInt("total");
        int collectedIdsCount = context.getAllUserIds().size();

        Assert.assertEquals(
                collectedIdsCount,
                total,
                "Total users from API does not match the number of collected user IDs"
        );
    }

    @Given("I make a search for user {int}")
    public void i_make_a_search_for_user(int userId) {
        Response response = usersClient.getSingleUser(userId);
        context.setLastResponse(response);
    }

    @Then("I should see the following user data")
    public void i_should_see_the_following_user_data(DataTable table) {
        Response response = context.getLastResponse();

        String expectedFirst = table.cell(1, 0);
        String expectedEmail = table.cell(1, 1);

        String actualFirst = response.jsonPath().getString("data.first_name");
        String actualEmail = response.jsonPath().getString("data.email");

        Assert.assertEquals(actualFirst, expectedFirst);
        Assert.assertEquals(actualEmail, expectedEmail);
    }

    @Then("I receive error code {int} in response")
    public void i_receive_error_code_in_response(int expectedStatus) {
        int actualStatus = context.getLastResponse().getStatusCode();
        Assert.assertEquals(
                actualStatus,
                expectedStatus,
                "Expected status " + expectedStatus + " but got " + actualStatus
        );
    }

    @Given("I create a user with following {string} {string}")
    public void i_create_a_user_with_following(String name, String job) {
        Response response = usersClient.createUser(name, job);
        context.setLastResponse(response);
    }

    @Then("response should contain the following data")
    public void response_should_contain_the_following_data(DataTable table) {

        Response response = context.getLastResponse();

        String actualName = response.jsonPath().getString("name");
        String actualJob  = response.jsonPath().getString("job");

        // Read expected values from the table, if any data rows exist
        List<Map<String, String>> rows = table.asMaps(String.class, String.class);

        if (!rows.isEmpty()) {
            // Table has at least one data row under the headers
            Map<String, String> expected = rows.get(0);
            String expectedName = expected.get("name");
            String expectedJob  = expected.get("job");

            if (expectedName != null) {
                Assert.assertEquals(
                        actualName,
                        expectedName,
                        "Name in response does not match expected"
                );
            }
            if (expectedJob != null) {
                Assert.assertEquals(
                        actualJob,
                        expectedJob,
                        "Job in response does not match expected"
                );
            }
        } else {
            // Only headers present: | name | job |
            // Validate status only
            Assert.assertEquals(
                    response.getStatusCode(),
                    201,
                    "Expected 201 Created for user creation"
            );
        }

        // id & createdAt should NOT be null in any case
        Assert.assertNotNull(
                response.jsonPath().getString("id"),
                "ID is null!"
        );
        Assert.assertNotNull(
                response.jsonPath().getString("createdAt"),
                "createdAt is null!"
        );
    }

    @Given("I login successfully with the following data")
    public void i_login_successfully_with_the_following_data(DataTable table) {

        Map<String, String> row = table.asMaps(String.class, String.class).get(0);

        String email = row.get("Email");
        String password = row.get("Password");

        Response response = usersClient.login(email, password);


        context.setLastResponse(response);
    }

    @Then("I should get a response code of {int}")
    public void i_should_get_a_response_code_of(Integer expectedStatus) {
        int actual = context.getLastResponse().getStatusCode();

        Assert.assertEquals(
                actual,
                expectedStatus.intValue(),
                "Expected status " + expectedStatus + " but got " + actual
        );
    }

    @Given("I login unsuccessfully with the following data")
    public void i_login_unsuccessfully_with_the_following_data(DataTable table) {

        // Get table values
        String email = table.cell(1, 0);
        String password = table.cell(1, 1);  // this will be an empty string "" for this scenario

        // Call the login API
        Response response = usersClient.login(email, password);
        context.setLastResponse(response);

    }

    @Then("I should see the following response message:")
    public void i_should_see_the_following_response_message(DataTable table) {

        // Table has a single cell: | "error": "Missing password" |
        String firstCell = table.asList().get(0);   // row 0, col 0

        // firstCell = "\"error\": \"Missing password\""
        // Remove quotes and take the part after the colon
        String expectedError = firstCell
                .replace("\"", "")        // error: Missing password
                .split(":", 2)[1]         // ["error", " Missing password"]
                .trim();                  // "Missing password"

        Response response = context.getLastResponse();
        String actualError = response.jsonPath().getString("error");

        Assert.assertEquals(
                actualError,
                expectedError,
                "Error message does not match!"
        );
    }

    @Given("I wait for the user list to load")
    public void i_wait_for_the_user_list_to_load() {
        // use a delay of 3 seconds as per ReqRes docs
        Response response = usersClient.getUsersWithDelay(3);

        context.setLastResponse(response);

        // store IDs for the uniqueness check
        List<Integer> ids = response.jsonPath().getList("data.id");
        context.setAllUserIds(ids);
    }

    @Then("I should see that every user has a unique id")
    public void i_should_see_that_every_user_has_a_unique_id() {

        List<Integer> ids = context.getAllUserIds();
        Set<Integer> uniqueIds = new HashSet<>(ids);

        Assert.assertEquals(uniqueIds.size(), ids.size(),
                "Duplicate user IDs found in delayed user list!");
    }

}
