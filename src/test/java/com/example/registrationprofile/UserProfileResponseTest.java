package com.example.registrationprofile;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class UserProfileResponseTest {

    @Test
    void testUserProfileResponseConstructor() {
        Long employeeId = 1L;
        String name = "John Doe";
        String email = "john.doe@example.com";
        LocalDate dob = LocalDate.of(1990, 1, 1);
        String imageUrl = "https://example.com/image.jpg";

        UserProfileResponse response = new UserProfileResponse(employeeId, name, email, dob, imageUrl);

        assertEquals(employeeId, response.getEmployeeId());
        assertEquals(name, response.getName());
        assertEquals(email, response.getEmail());
        assertEquals(dob, response.getDob());
        assertEquals(imageUrl, response.getImageUrl());
    }

    @Test
    void testGetEmployeeId() {
        Long employeeId = 1L;
        String name = "John Doe";
        String email = "john.doe@example.com";
        LocalDate dob = LocalDate.of(1990, 1, 1);
        String imageUrl = "https://example.com/image.jpg";

        UserProfileResponse response = new UserProfileResponse(employeeId, name, email, dob, imageUrl);

        assertEquals(employeeId, response.getEmployeeId());
    }

    @Test
    void testGetName() {
        Long employeeId = 1L;
        String name = "John Doe";
        String email = "john.doe@example.com";
        LocalDate dob = LocalDate.of(1990, 1, 1);
        String imageUrl = "https://example.com/image.jpg";

        UserProfileResponse response = new UserProfileResponse(employeeId, name, email, dob, imageUrl);

        assertEquals(name, response.getName());
    }

    @Test
    void testGetEmail() {
        Long employeeId = 1L;
        String name = "John Doe";
        String email = "john.doe@example.com";
        LocalDate dob = LocalDate.of(1990, 1, 1);
        String imageUrl = "https://example.com/image.jpg";

        UserProfileResponse response = new UserProfileResponse(employeeId, name, email, dob, imageUrl);

        assertEquals(email, response.getEmail());
    }

    @Test
    void testGetDob() {
        Long employeeId = 1L;
        String name = "John Doe";
        String email = "john.doe@example.com";
        LocalDate dob = LocalDate.of(1990, 1, 1);
        String imageUrl = "https://example.com/image.jpg";

        UserProfileResponse response = new UserProfileResponse(employeeId, name, email, dob, imageUrl);

        assertEquals(dob, response.getDob());
    }

    @Test
    void testGetImageUrl() {
        Long employeeId = 1L;
        String name = "John Doe";
        String email = "john.doe@example.com";
        LocalDate dob = LocalDate.of(1990, 1, 1);
        String imageUrl = "https://example.com/image.jpg";

        UserProfileResponse response = new UserProfileResponse(employeeId, name, email, dob, imageUrl);

        assertEquals(imageUrl, response.getImageUrl());
    }

    @Test
    void testNullEmployeeId() {
        Long employeeId = null;
        String name = "John Doe";
        String email = "john.doe@example.com";
        LocalDate dob = LocalDate.of(1990, 1, 1);
        String imageUrl = "https://example.com/image.jpg";

        UserProfileResponse response = new UserProfileResponse(employeeId, name, email, dob, imageUrl);

        assertEquals(employeeId, response.getEmployeeId());
    }

    @Test
    void testNullName() {
        Long employeeId = 1L;
        String name = null;
        String email = "john.doe@example.com";
        LocalDate dob = LocalDate.of(1990, 1, 1);
        String imageUrl = "https://example.com/image.jpg";

        UserProfileResponse response = new UserProfileResponse(employeeId, name, email, dob, imageUrl);

        assertEquals(name, response.getName());
    }

    @Test
    void testNullEmail() {
        Long employeeId = 1L;
        String name = "John Doe";
        String email = null;
        LocalDate dob = LocalDate.of(1990, 1, 1);
        String imageUrl = "https://example.com/image.jpg";

        UserProfileResponse response = new UserProfileResponse(employeeId, name, email, dob, imageUrl);

        assertEquals(email, response.getEmail());
    }

    @Test
    void testNullDob() {
        Long employeeId = 1L;
        String name = "John Doe";
        String email = "john.doe@example.com";
        LocalDate dob = null;
        String imageUrl = "https://example.com/image.jpg";

        UserProfileResponse response = new UserProfileResponse(employeeId, name, email, dob, imageUrl);

        assertEquals(dob, response.getDob());
    }

    @Test
    void testNullImageUrl() {
        Long employeeId = 1L;
        String name = "John Doe";
        String email = "john.doe@example.com";
        LocalDate dob = LocalDate.of(1990, 1, 1);
        String imageUrl = null;

        UserProfileResponse response = new UserProfileResponse(employeeId, name, email, dob, imageUrl);

        assertEquals(imageUrl, response.getImageUrl());
    }

    @Test
    void testEmptyName() {
        Long employeeId = 1L;
        String name = "";
        String email = "john.doe@example.com";
        LocalDate dob = LocalDate.of(1990, 1, 1);
        String imageUrl = "https://example.com/image.jpg";

        UserProfileResponse response = new UserProfileResponse(employeeId, name, email, dob, imageUrl);

        assertEquals(name, response.getName());
    }

    @Test
    void testEmptyEmail() {
        Long employeeId = 1L;
        String name = "John Doe";
        String email = "";
        LocalDate dob = LocalDate.of(1990, 1, 1);
        String imageUrl = "https://example.com/image.jpg";

        UserProfileResponse response = new UserProfileResponse(employeeId, name, email, dob, imageUrl);

        assertEquals(email, response.getEmail());
    }

    @Test
    void testEmptyImageUrl() {
        Long employeeId = 1L;
        String name = "John Doe";
        String email = "john.doe@example.com";
        LocalDate dob = LocalDate.of(1990, 1, 1);
        String imageUrl = "";

        UserProfileResponse response = new UserProfileResponse(employeeId, name, email, dob, imageUrl);

        assertEquals(imageUrl, response.getImageUrl());
    }
}