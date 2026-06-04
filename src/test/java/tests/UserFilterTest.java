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

public class UserFilterTest extends BaseTest {

    private final UserClient client = new UserClient();

    @Test(
            dataProvider = "filterData",
            dataProviderClass = UserDataProvider.class
    )
    public void testFiltering(
            String filterType,
            Object value,
            int expectedStatus,
            String expectedName,
            Integer expectedSize) {

        Response response = switch (filterType) {
            case "age" -> client.getUsersByAge((Integer) value);
            case "gender" -> client.getUsersByGender((String) value);
            default -> throw new IllegalArgumentException("Unknown filter: " + filterType);
        };

        Assert.assertEquals(response.statusCode(), expectedStatus);

        if (expectedName != null) {
            List<User> users = JsonUtils.toList(
                    response.asString(),
                    new TypeReference<List<User>>() {}
            );
            Assert.assertEquals(users.size(), (int) expectedSize);
            Assert.assertEquals(users.get(0).getName(), expectedName);
        }
    }
}
