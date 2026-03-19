## Passenger App QA Automation

Appium project for passenger app automation com.icabbi.app.tests

### Pre-requisite

To run, you need to have JAVA on your computer and the JAVA_HOME and ANDROID_HOME variables globally registered in this path:

```
ANDROID_HOME=/Users/YOURUSER/Library/Android/sdk 

JAVA_HOME=$(/usr/libexec/java_home)
```

### Appium Setup

Run the following commands to install required packages

```
$ npm install appium -g
$ mvn compile
```

Start the appium server in terminal (or start it from the Appium Desktop App)

```
$ npm run appium
```

**Appium Inspector**: 
It is stongly suggested to install Appium Inspector application as this has element inspector which can help to map elements on each screen within the app - https://github.com/appium/appium-inspector

To connect to a running emulator you must start an appium session:
appium --port=11548

You then connect to that session from Appium Inspector:<br>
Remote Host: 127.0.0.1<br>
Remote Port: 11548<br>
Remote Path: /wd/hub<br>
Desired Capabilities:
```
{
  "appium:automationName": "UIAutomator2",
  "platformName": "android"
}
```


### Run iOS Tests

Once you have downloaded the app for testing locally, you need to unzip the IOS application and move the .app file into /src/apps/ios folder
 as .zip does not work in simulator.<br>
Bitrise workflow is stable running tests against iOS version xxx, local setup should reflect this setup.<br>
It is necessary to pay attention that the version and name of the device are correctly specified in the configurations.<br>

Xcode: To run the simulator, first choose the desired simulator from the pull down right of the the "Run" and "Stop" icons, then hit the "Run".

Run all tests
```
npm test
```

Run IOS tests
```
OS=ios npm run test
```

Or you need to change getDriver method in Base Test class and then run from the test class.

### Run Android Tests

Once you have downloaded the app for testing locally simply move the APK into the /src/apps/android folder.<br>
To use the emulator, you need to have the latest version of Android Studio installed.<br>
Bitrise workflow is stable running tests against Android version pixel_2 API 29, local setup should reflect this setup.<br>
It is necessary to pay attention that the version and name of the device are correctly specified in the configurations.<br>

Android Studio: To run the emulator, you must install Android Studio, including Device Manager, in Device Manager you create the device, example: Pixel 2 API 29 and start the emulator.

Run all tests
```
npm test
```

Run Android tests
```
OS=android npm run test
```

Run IOS tests
```
OS=ios npm run test
```
Or you need to change getDriver method in Base Test class and then run from the test class.

### Run Android Tests
Bitrise tests are ran from Bitrise app **Android Passenger App - DEV**.<br>
The nightly run is scheduled for 3am.<br>
To run tests in Bitrise you access the latest build and rebuild.<br>
The Bitrise workflow can also be modified from Workflow editor.<br>

**Bitrise Reports**

Check Bitrise CI Test Reports Add-on which has full html report.<br>
Artifacts contain the build of the app tested and screenshots(and screen recordings) for every test.<br>

### Screen Recording

To enable screen recording uncomment the following lines in BaseTest.java.<br>
In setup method: driver.startScreenRecording();<br>
In dispose method: driver.stopRecordingScreen(testFinishTimestamp+"screenRecording");<br>

In Bitrise, edit the Export Screenshot step and uncomment the following line:<br>
cp "$BITRISE_SOURCE_DIR/passenger-app-qa-automation/target/"*.mp4 "$BITRISE_DEPLOY_DIR"<br>

Screen recordings will now be available in the Artifacts tab after the bitrise run - screen recording may slow down the test run significantly 

### Possible Errors

You may encounter errors on first run most probably due to setup issues

ERROR 1

If you have an error saying that "carthage is not installed", installed it:
```
brew install carthage
```

ERROR 2

If the IOS simulator complains that it does not find IOS version, check the IOS BaseTest capabilities and change the IOS VERSION to whatever your simulator runs on (with equivalent devices)

ERROR 3

If the IOS app does not start and shows a message saying it can not be opened because it's not from an identified developer, you need to change permissions.
To do so, open a terminal and type
```
sudo spctl --master-disable
```
