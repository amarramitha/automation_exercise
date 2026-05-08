package com.automation.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;

public class ScreenshotUtil {

    public static String capture(WebDriver driver, String testName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            String folder = "test-output/screenshots/";
            new File(folder).mkdirs();

            String path = folder + testName + "_" + System.currentTimeMillis() + ".png";

            FileUtils.copyFile(src, new File(path));

            return path;


        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
