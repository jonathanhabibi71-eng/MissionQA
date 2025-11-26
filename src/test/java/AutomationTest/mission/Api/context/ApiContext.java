package AutomationTest.mission.Api.context;

import io.restassured.response.Response;

import java.util.List;

public class ApiContext {

    private Response lastResponse;
    private List<Integer> allUserIds;

    public Response getLastResponse() {
        return lastResponse;
    }

    public void setLastResponse(Response lastResponse) {
        this.lastResponse = lastResponse;
    }

    public List<Integer> getAllUserIds() {
        return allUserIds;
    }

    public void setAllUserIds(List<Integer> allUserIds) {
        this.allUserIds = allUserIds;
    }
}
