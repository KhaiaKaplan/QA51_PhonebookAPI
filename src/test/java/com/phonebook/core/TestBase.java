package com.phonebook.core;

import com.phonebook.utils.PropertiesLoader;
import io.restassured.RestAssured;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.lang.reflect.Method;
import java.util.Arrays;

public class TestBase {

    // public static final String TOKEN = "eyJhbGciOiJIUzI1NiJ9.eyJyb2xlcyI6WyJST0xFX1VTRVIiXSwic3ViIjoibGVub0BnbWFpbC5jb20iLCJpc3MiOiJSZWd1bGFpdCIsImV4cCI6MTc1NzQzNDkyNiwiaWF0IjoxNzU2ODM0OTI2fQ.2BGDmmm0m6fIggTcTb3TtDjLx5Fh57N_AbNMo-wdDqs";
    public static final String AUTH = "Authorization";

    public static Logger logger = LoggerFactory.getLogger(TestBase.class);

    @BeforeMethod
    public void init(Method method, Object[] p) {
        RestAssured.baseURI = PropertiesLoader.loadProperty("uri");
        RestAssured.basePath = PropertiesLoader.loadProperty("path");

        logger.info("Start test: {} with data: {}",method.getName(), Arrays.asList(p));
    }

    @AfterMethod
    public void stopTest(ITestResult result) {
        if (result.isSuccess()) {
            logger.info("PASSED: {}",result.getMethod().getMethodName() );
        }else {
            logger.error("FAILED: {}",result.getMethod().getMethodName());
        }
        logger.info("*******************************************");
    }
}
