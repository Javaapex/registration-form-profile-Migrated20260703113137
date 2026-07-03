package com.example.registrationprofile;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import java.time.LocalDate;

public class UserTest {

    private User user;

    @BeforeEach
    public void setup() {
        user = new User();
    }

    @Test
    public void testGetId() {
        Long id = 1L;
        user.setId(id);
        assertEquals(id, user.getId());
    }

    @Test
    public void testSetId() {
        Long id = 1L;
        user.setId(id);
        assertEquals(id, user.getId());
    }

    @Test
    public void testGetName() {
        String name = "John Doe";
        user.setName(name);
        assertEquals(name, user.getName());
    }

    @Test
    public void testSetName() {
        String name = "John Doe";
        user.setName(name);
        assertEquals(name, user.getName());
    }

    @Test
    public void testGetEmail() {
        String email = "johndoe@example.com";
        user.setEmail(email);
        assertEquals(email, user.getEmail());
    }

    @Test
    public void testSetEmail() {
        String email = "johndoe@example.com";
        user.setEmail(email);
        assertEquals(email, user.getEmail());
    }

    @Test
    public void testGetPassword() {
        String password = "password123";
        user.setPassword(password);
        assertEquals(password, user.getPassword());
    }

    @Test
    public void testSetPassword() {
        String password = "password123";
        user.setPassword(password);
        assertEquals(password, user.getPassword());
    }

    @Test
    public void testGetDob() {
        LocalDate dob = LocalDate.of(1990, 1, 1);
        user.setDob(dob);
        assertEquals(dob, user.getDob());
    }

    @Test
    public void testSetDob() {
        LocalDate dob = LocalDate.of(1990, 1, 1);
        user.setDob(dob);
        assertEquals(dob, user.getDob());
    }

    @Test
    public void testGetImageUrl() {
        String imageUrl = "https://example.com/image.jpg";
        user.setImageUrl(imageUrl);
        assertEquals(imageUrl, user.getImageUrl());
    }

    @Test
    public void testSetImageUrl() {
        String imageUrl = "https://example.com/image.jpg";
        user.setImageUrl(imageUrl);
        assertEquals(imageUrl, user.getImageUrl());
    }

    @Test
    public void testNullId() {
        user.setId(null);
        assertNull(user.getId());
    }

    @Test
    public void testNullName() {
        user.setName(null);
        assertNull(user.getName());
    }

    @Test
    public void testNullEmail() {
        user.setEmail(null);
        assertNull(user.getEmail());
    }

    @Test
    public void testNullPassword() {
        user.setPassword(null);
        assertNull(user.getPassword());
    }

    @Test
    public void testNullDob() {
        user.setDob(null);
        assertNull(user.getDob());
    }

    @Test
    public void testNullImageUrl() {
        user.setImageUrl(null);
        assertNull(user.getImageUrl());
    }

    @Test
    public void testEmptyName() {
        user.setName("");
        assertEquals("", user.getName());
    }

    @Test
    public void testEmptyEmail() {
        user.setEmail("");
        assertEquals("", user.getEmail());
    }

    @Test
    public void testEmptyPassword() {
        user.setPassword("");
        assertEquals("", user.getPassword());
    }

    @Test
    public void testEmptyImageUrl() {
        user.setImageUrl("");
        assertEquals("", user.getImageUrl());
    }
}