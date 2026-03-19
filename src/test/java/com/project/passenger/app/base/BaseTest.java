package com.project.passenger.app.base;

import com.project.passenger.app.data.GlobalVariables;
import com.project.passenger.app.data.TestData;
import com.project.passenger.app.driver.*;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.NoSuchSessionException;
import org.openqa.selenium.SessionNotCreatedException;
import org.openqa.selenium.WebElement;
import org.junit.rules.TestName;
import org.junit.rules.TestRule;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;
import org.testng.IRetryAnalyzer;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.IOException;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.util.Arrays;
import java.util.stream.Collectors;

public class BaseTest implements TestRule, IRetryAnalyzer {
    protected projectDriver driver;
    public final TestName testName = new TestName();
    private static int MAX_RETRY_COUNT = 0;
    private int retryCount = 0;

    @BeforeSuite
    @org.testng.annotations.Parameters({"testRail", "retry", "project", "regressionApp", "buildNumber", "regression", "platform"})
    public void
    before_suite(@Optional String testRail, @Optional int retry, @Optional String project, @Optional String regressionApp, @Optional String buildNumber, @Optional String regression, @Optional String platform, final ITestContext testContext) throws IOException {

        GlobalVariables.setProject(project);
        GlobalVariables.setRegressionApp(regressionApp);
        GlobalVariables.setBuildNumber(buildNumber);
        GlobalVariables.setTestTime(TestData.currentTime());
        GlobalVariables.setRegression(regression);
        GlobalVariables.setPlatform(platform);

        String suiteName = testContext.getCurrentXmlTest().getSuite().getName() + "_" + TestData.todaysDate() + "_" + GlobalVariables.getTestTime();

        MAX_RETRY_COUNT = retry;

    }

    @BeforeMethod
    @org.testng.annotations.Parameters(value = {"device", "version", "platform"})
    public void setup(final ITestContext testContext, Method method, @Optional String device, @Optional String version, @Optional String platform) {
        GlobalVariables.setVersion(version);
        GlobalVariables.setPlatform(platform);
        GlobalVariables.setDevice(device);
        GlobalVariables.setMethodName(method.getName());
        GlobalVariables.setTestName(testContext.getName());
        GlobalVariables.setSuiteName(testContext.getCurrentXmlTest().getSuite().getName());

        System.out.println("Test name :: " + testContext.getName());
        System.out.println("suite name :: " + GlobalVariables.getSuiteName());
        System.out.println("class :: " + method.getDeclaringClass());
        System.out.println("method :: " + method.getName());
        System.out.println("method(GlobalVariables) :: " + GlobalVariables.getMethodName());
        System.out.println("device :: " + GlobalVariables.getDevice());
        System.out.println("version :: " + GlobalVariables.getVersion());
        System.out.println("platform :: " + GlobalVariables.getPlatform());

        DriverInitialization initializationCallback = new DriverInitialization() {
            @Override
            public <D extends AppiumDriver, E extends WebElement> void onBeforeInitialization(projectDriverBase<D, E> driver) {

            }


        };

//        DriverInitialization initializationCallback = new DriverInitialization() {
//            @Override
//            public <D extends AppiumDriver, E extends WebElement> void onBeforeInitialization(projectDriverBase<D, E> driver) {
//            }
//        };

        try {
            driver = setInternationalization(testContext.getName() + "." + method.getName(), initializationCallback);
            driver.setLocation(TestData.LOCATION_LATITUDE, TestData.LOCATION_LONGITUDE);

//            driver.nameTestLambda(testContext.getName() + "_" + method.getName());
        } catch (MalformedURLException e) {
            System.err.println("Failed to terminate the app. Exception: " + e.getMessage());
            // Optionally log the stack trace
            e.printStackTrace();
//            fail("Driver initialization failed ");
        } catch (NoSuchSessionException n) {
            System.err.println("Failed to terminate the app. Exception: " + n.getMessage());
            // Optionally log the stack trace
            n.printStackTrace();
//            fail("Driver initialization failed ");
        } catch (SessionNotCreatedException s) {
            System.err.println("Failed to terminate the app. Exception: " + s.getMessage());
            // Optionally log the stack trace
            s.printStackTrace();
//            fail("Driver initialization failed ");
        }
    }

    @AfterMethod
    public void dispose(final ITestContext testContext, Method method, ITestResult result) {
        String errorMessage = "";


        System.out.println("PAGE XML::: " + driver.currentPageSourceXML());

        if (result.getStatus() == 2) {
            String message = "No message seen, please add one to the assert";
            if (result.getThrowable().getMessage() != null) {
                message = result.getThrowable().getMessage();
            }

            String stackTraceString = Arrays.stream(result.getThrowable().getStackTrace())
                    .map(StackTraceElement::toString)
                    .collect(Collectors.joining("\\n"));

            errorMessage = message +
                    "\\n 🔍 *TestClass:* " + result.getInstanceName() +  // Magnifying glass emoji for class
                    "\\n 🛠 *Method:* " + result.getMethod().getMethodName() +  // Tool emoji for method
                    "\\n " +
                    "\\n 💥 *STACK TRACE* " +  // Explosion emoji for stack trace
                    "\\n " + stackTraceString;

            //add stack trace here
        }

//        driver.setTestResultLambda(result.getStatus());

//        driver.terminateApp();
        driver.quit();
        driver.sleep(1000);//End of test pause
    }

    @AfterSuite
    @org.testng.annotations.Parameters({"testRail"})
    public void after_suite(@Optional String testRail, final ITestContext testContext) throws Exception {
        driver.sleep(10000);//End of suite pause

    }

    protected static projectDriver getDriver(DriverInitialization initializationCallback) throws MalformedURLException {
        return getDriver("en", "GB", initializationCallback);
    }

    protected static projectDriver getDriver(String language, String country, DriverInitialization initializationCallback) throws MalformedURLException {
        String platform = GlobalVariables.getPlatform();
        System.out.println("\nPlatform: " + platform + " - " + language + "/" + country);

        if ("ios".equalsIgnoreCase(platform)) {
            System.out.println("Create IOS Driver");
            return new projectIOSDriver(language, country, initializationCallback);
        } else {
            System.out.println("Create Android Driver");
            return new projectAndroidDriver(language, country, initializationCallback);
//            return new ElementUtilititesIOS(language, country, initializationCallback); // use this when testing iOS locally
        }
    }

    @Override
    public Statement apply(Statement base, Description description) {
        System.out.println("Scenario: " + testName.getMethodName());
        return null;
    }

    private static projectDriver setInternationalization(String methodName, DriverInitialization initializationCallback) throws MalformedURLException {
        if (methodName.contains("French")) {
            return getDriver("fr", "FR", initializationCallback);
        } else if (methodName.contains("Spanish")) {
            return getDriver("es", "ES", initializationCallback);
        } else if (methodName.contains("Finnish")) {
            return getDriver("fi", "FI", initializationCallback);
        } else if (methodName.contains("Dutch")) {
            return getDriver("nl", "NL", initializationCallback);
        } else if (methodName.contains("appFlowLocalizationFallback")) {
            return getDriver("de", "DE", initializationCallback);
        } else {
            return getDriver(initializationCallback);
        }
    }

    @Override
    public boolean retry(ITestResult result) {
        if (retryCount < MAX_RETRY_COUNT) {
            retryCount++;
            return true;
        }
        return false;
    }
}