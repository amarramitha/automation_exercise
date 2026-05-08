package com.automation.bases;

import com.automation.listeners.TestListener;
import org.testng.Assert;

public class BaseTestUtil {

    public void logStep(String message) {
        TestListener.getTest().info(message);
    }

    public void verifyTrue(boolean condition, String successMsg, String failMsg) {
        if (condition) {
            TestListener.getTest().pass(successMsg);
            Assert.assertTrue(true);
        } else {
            TestListener.getTest().fail(failMsg);
            Assert.fail(failMsg);
        }
    }
}
