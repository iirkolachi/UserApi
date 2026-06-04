package tests;

import database.DatabaseHelper;
import listeners.TestResultListener;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import utils.ApiConfig;
import utils.WireMockSupport;

@Listeners(TestResultListener.class)
public class BaseTest {

    @BeforeSuite(alwaysRun = true)
    public static void beforeSuite() throws Exception {
        WireMockSupport.start();
        ApiConfig.setup(WireMockSupport.getPort());
        DatabaseHelper.createTable();
    }

    @AfterSuite(alwaysRun = true)
    public static void afterSuite() {
        WireMockSupport.stop();
    }
}
