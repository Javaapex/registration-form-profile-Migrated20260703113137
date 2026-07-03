package com.example.registrationprofile;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

public class LoginRequestTest {

    private LoginRequest loginRequest;

    @BeforeEach
    public void setup() {
        loginRequest = new LoginRequest();
    }

    @Test
    public void testGetEmail_DefaultValue() {
        assertEquals(null, loginRequest.getEmail());
    }

    @Test
    public void testSetEmail_ValidValue() {
        String email = "test@example.com";
        loginRequest.setEmail(email);
        assertEquals(email, loginRequest.getEmail());
    }

    @Test
    public void testSetEmail_NullValue() {
        loginRequest.setEmail(null);
        assertNull(loginRequest.getEmail());
    }

    @Test
    public void testSetEmail_EmptyValue() {
        loginRequest.setEmail("");
        assertEquals("", loginRequest.getEmail());
    }

    @Test
    public void testGetPassword_DefaultValue() {
        assertEquals(null, loginRequest.getPassword());
    }

    @Test
    public void testSetPassword_ValidValue() {
        String password = "password123";
        loginRequest.setPassword(password);
        assertEquals(password, loginRequest.getPassword());
    }

    @Test
    public void testSetPassword_NullValue() {
        loginRequest.setPassword(null);
        assertNull(loginRequest.getPassword());
    }

    @Test
    public void testSetPassword_EmptyValue() {
        loginRequest.setPassword("");
        assertEquals("", loginRequest.getPassword());
    }
}