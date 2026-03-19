package com.project.passenger.app.data;

public class GlobalVariables {
    // Declare global variables
    private static String device;
    private static String version;
    private static String platform;
    private static String methodName;
    private static String testName;
    private static String suiteName;
    private static String testRun;
    private static String project;
    private static String regressionApp;
    private static String regression;
    private static String testTime;
    private static String buildNumber;

    // Getter methods
    public synchronized static String getDevice() {
        return device;
    }

    public synchronized static String getVersion() {
        return version;
    }

    public synchronized static String getPlatform() {
        return platform;
    }

    public synchronized static String getMethodName() {
        return methodName;
    }

    public synchronized static String getTestName() {
        return testName;
    }

    public synchronized static String getSuiteName() {
        return suiteName;
    }

    // Setter methods
    public synchronized static void setDevice(String newDevice) {
        device = newDevice;
    }

    public synchronized static void setVersion(String newVersion) {
        version = newVersion;
    }

    public synchronized static void setPlatform(String newPlatform) {
        platform = newPlatform;
    }

    public synchronized static void setMethodName(String newMethodName) {
        methodName = newMethodName;
    }

    public synchronized static void setTestName(String newTestName) {
        testName = newTestName;
    }

    public synchronized static void setSuiteName(String suiteName) {
        GlobalVariables.suiteName = suiteName;
    }

    public static String getTestRun() {
        return testRun;
    }

    public static void setTestRun(String testRun) {
        GlobalVariables.testRun = testRun;
    }

    public static String getProject() {
        return project;
    }

    public static void setProject(String project) {
        GlobalVariables.project = project;
    }

    public static String getRegressionApp() {
        return regressionApp;
    }

    public static void setRegressionApp(String regressionApp) {
        GlobalVariables.regressionApp = regressionApp;
    }

    public static String getBuildNumber() {
        return buildNumber;
    }

    public static void setBuildNumber(String buildNumber) {
        GlobalVariables.buildNumber = buildNumber;
    }

    public static String getTestTime() {
        return testTime;
    }

    public static void setTestTime(String testTime) {
        GlobalVariables.testTime = testTime;
    }


    public static String getRegression() {
        return regression;
    }

    public static void setRegression(String regression) {
        GlobalVariables.regression = regression;
    }
}
