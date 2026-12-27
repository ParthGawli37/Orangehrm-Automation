package executor;

import base.DriverFactory;
import pages.LoginPage;
import utils.ConfigReader;
import utils.WaitUtil;

public abstract class BaseExecutor {

    protected static void resetToLoginPage() {

        var driver =
                DriverFactory.getDriver();

        if (driver == null) {

            throw new RuntimeException(
                    "Driver is null"
            );
        }

        // Leave the current page first, so its background requests cannot
        // restore the old session after the cookies are deleted.
        driver.get(
                ConfigReader.getApplicationUrl()
        );

        driver.manage().deleteAllCookies();

        driver.get(
                ConfigReader.getApplicationUrl()
        );
    }

    /** Logs in and waits until the application has left the login page. */
    protected static void login() {

        for (int attempt = 0; attempt < 2; attempt++) {

            new LoginPage().login(
                    ConfigReader.getUsername(),
                    ConfigReader.getPassword()
            );

            if (WaitUtil.waitForUrlContains("/dashboard/")) {
                return;
            }

            // The public site sometimes drops a login, so start over once.
            resetToLoginPage();
        }

        throw new IllegalStateException(
                "Login did not reach the dashboard"
        );
    }
}
