package com.company.gorest.base;

import com.company.gorest.utils.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

import java.io.PrintStream;

public class BaseTest {

    protected RequestSpecification requestSpec;

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = ConfigReader.get("base.url");

        requestSpec = RestAssured.given()
                .filter(new RequestLoggingFilter(System.out))
                .filter(new ResponseLoggingFilter(System.out))
                .header("Authorization", "Bearer " + ConfigReader.get("auth.token"))
                .contentType("application/json");
    }
}
