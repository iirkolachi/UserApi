package tests;

import client.UserClient;
import com.fasterxml.jackson.core.type.TypeReference;
import dataprovider.UserDataProvider;
import io.restassured.response.Response;
import model.User;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.JsonUtils;

import java.util.List;

public class UserApiTest extends BaseTest {

    private final UserClient client = new UserClient();

    @Test(
            dataProvider = "allUsersData",
            dataProviderClass = UserDataProvider.class
    )
    public void testGetAllUsers_Positive(
            int expectedStatus,
            int expectedSize,
            String expectedName) {

        Response response = client.getAllUsers();

        Assert.assertEquals(response.statusCode(), expectedStatus);

        List<User> users = JsonUtils.toList(
                response.asString(),
                new TypeReference<List<User>>() {}
        );

        Assert.assertEquals(users.size(), expectedSize);
        Assert.assertEquals(users.get(0).getName(), expectedName);
    }

    @Test(
            dataProvider = "serverErrorData",
            dataProviderClass = UserDataProvider.class
    )
    public void testInternalServerError_Negative(int expectedStatus) {

        Response response = client.getUsersWithError();

        Assert.assertEquals(response.statusCode(), expectedStatus);
    }
}