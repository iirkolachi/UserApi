package dataprovider;

import org.testng.annotations.DataProvider;

public class UserDataProvider {

    @DataProvider(name = "allUsersData")
    public Object[][] allUsersData() {
        return new Object[][]{
                {200, 2, "Alice"}
        };
    }

    @DataProvider(name = "serverErrorData")
    public Object[][] serverErrorData() {
        return new Object[][]{
                {500}
        };
    }

    @DataProvider(name = "filterData")
    public Object[][] filterData() {
        return new Object[][]{
                {"age", 30, 200, "Alice", 1},
                {"gender", "male", 200, "Bob", 1},
                {"age", -1, 400, null, null},
                {"gender", "unknown", 422, null, null}
        };
    }
}
