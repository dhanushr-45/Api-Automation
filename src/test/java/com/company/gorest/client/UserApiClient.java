package com.company.gorest.client;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class UserApiClient {

    public Response createUser(RequestSpecification spec, Object body) {
        return spec.body(body).post("/public/v2/users");
    }

    public Response getUser(RequestSpecification spec, int id) {
        return spec.get("/public/v2/users/" + id);
    }

    public Response updateUser(RequestSpecification spec, int id, Object body) {
        return spec.body(body).put("/public/v2/users/" + id);
    }

    public Response deleteUser(RequestSpecification spec, int id) {
        return spec.delete("/public/v2/users/" + id);
    }
}
