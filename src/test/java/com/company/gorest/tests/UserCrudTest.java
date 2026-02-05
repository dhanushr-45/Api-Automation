package com.company.gorest.tests;

import com.company.gorest.base.BaseTest;
import com.company.gorest.client.UserApiClient;
import com.company.gorest.models.User;
import com.company.gorest.utils.TestDataUtil;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserCrudTest extends BaseTest {

    UserApiClient client = new UserApiClient();
    User user;
    int userId;

    @Test(priority = 1)
    public void createUser() {
    System.out.println("\n===== CREATE USER =====");

    user = TestDataUtil.createUserPayload();
    System.out.println("Request Payload: " + user.getEmail());

    Response response = client.createUser(requestSpec, user);

    Assert.assertEquals(response.statusCode(), 201);

    userId = response.jsonPath().getInt("id");
    System.out.println("Created User ID: " + userId);
}


    @Test(priority = 2)
public void getUser() {
    System.out.println("\n===== GET USER =====");

    Response response = client.getUser(requestSpec, userId);

    Assert.assertEquals(response.statusCode(), 200);
    Assert.assertEquals(response.jsonPath().getString("email"), user.getEmail());

    System.out.println("Fetched Email: " + response.jsonPath().getString("email"));
}


    @Test(priority = 3)
public void updateUser() {
    System.out.println("\n===== UPDATE USER =====");

    user.setName("Updated User");
    Response response = client.updateUser(requestSpec, userId, user);

    Assert.assertEquals(response.statusCode(), 200);
    Assert.assertEquals(response.jsonPath().getString("name"), "Updated User");

    System.out.println("Updated Name Verified");
}


    @Test(priority = 4)
public void deleteUser() {
    System.out.println("\n===== DELETE USER =====");

    Response response = client.deleteUser(requestSpec, userId);
    Assert.assertEquals(response.statusCode(), 204);

    System.out.println("User deleted successfully");
}


    @Test(priority = 5)
public void verifyDeletedUser() {
    System.out.println("\n===== VERIFY USER DELETION =====");

    Response response = client.getUser(requestSpec, userId);
    Assert.assertEquals(response.statusCode(), 404);

    System.out.println("Verified user no longer exists");
}

}
