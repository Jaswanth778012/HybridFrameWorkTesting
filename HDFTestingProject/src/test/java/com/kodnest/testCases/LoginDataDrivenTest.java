package com.kodnest.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.kodnest.PageObjects.HomePage;
import com.kodnest.PageObjects.LoginPage;
import com.kodnest.PageObjects.MyAccountPage;
import com.kodnest.testBase.BaseClass;
import com.kodnest.utilities.DataProviderClass;

public class LoginDataDrivenTest
        extends BaseClass {

    @Test(groups={"regression","master"},
            dataProvider="LoginData",
            dataProviderClass=DataProviderClass.class)

    public void verify_login_ddt(
            String email,
            String pwd,
            String exp) {

        logger.info("Starting DDT Login Test");

        HomePage hp =
                new HomePage(driver);

        hp.myAccount();

        hp.login();

        LoginPage lp =
                new LoginPage(driver);

        lp.sendEmail(email);

        lp.sendPassword(pwd);

        lp.clickLogin();

        MyAccountPage mp =
                new MyAccountPage(driver);

        boolean targetPage =
                mp.isMyAccountPageExists();

        if(exp.equalsIgnoreCase("Valid")) {

            if(targetPage) {

                mp.clickLogout();

                Assert.assertTrue(true);

            } else {

                Assert.assertTrue(false);
            }

        } else {

            if(targetPage) {

                mp.clickLogout();

                Assert.assertTrue(false);

            } else {

                Assert.assertTrue(true);
            }
        }

        logger.info("DDT Login Test Completed");
    }
}