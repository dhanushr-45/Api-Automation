package com.company.gorest.utils;

import com.company.gorest.models.User;
import java.util.UUID;

public class TestDataUtil {

    public static User createUserPayload() {
        User user = new User();
        user.setName("Test User");
        user.setEmail("test_" + UUID.randomUUID() + "@mail.com");
        user.setGender("male");
        user.setStatus("active");
        return user;
    }
}
