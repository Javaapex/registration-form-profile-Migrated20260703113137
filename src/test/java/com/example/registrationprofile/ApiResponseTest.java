package com.example.registrationprofile;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class ApiResponseTest {

    @Test
    void testConstructorSuccessTrue() {
        ApiResponse apiResponse = new ApiResponse(true, "Test message");
        assertEquals(true, apiResponse.isSuccess());
        assertEquals("Test message", apiResponse.getMessage());
    }

    @Test
    void testConstructorSuccessFalse() {
        ApiResponse apiResponse = new ApiResponse(false, "Test message");
        assertEquals(false, apiResponse.isSuccess());
        assertEquals("Test message", apiResponse.getMessage());
    }

    @Test
    void testConstructorNullMessage() {
        ApiResponse apiResponse = new ApiResponse(true, null);
        assertEquals(true, apiResponse.isSuccess());
        assertEquals(null, apiResponse.getMessage());
    }

    @Test
    void testSetSuccessTrue() {
        ApiResponse apiResponse = new ApiResponse(false, "Test message");
        apiResponse.setSuccess(true);
        assertEquals(true, apiResponse.isSuccess());
    }

    @Test
    void testSetSuccessFalse() {
        ApiResponse apiResponse = new ApiResponse(true, "Test message");
        apiResponse.setSuccess(false);
        assertEquals(false, apiResponse.isSuccess());
    }

    @Test
    void testSetMessage() {
        ApiResponse apiResponse = new ApiResponse(true, "Test message");
        apiResponse.setMessage("New message");
        assertEquals("New message", apiResponse.getMessage());
    }

    @Test
    void testSetMessageNull() {
        ApiResponse apiResponse = new ApiResponse(true, "Test message");
        apiResponse.setMessage(null);
        assertEquals(null, apiResponse.getMessage());
    }

    @Test
    void testGetMessage() {
        ApiResponse apiResponse = new ApiResponse(true, "Test message");
        assertEquals("Test message", apiResponse.getMessage());
    }

    @Test
    void testGetSuccess() {
        ApiResponse apiResponse = new ApiResponse(true, "Test message");
        assertEquals(true, apiResponse.isSuccess());
    }

    @Test
    void testIsSuccess() {
        ApiResponse apiResponse = new ApiResponse(true, "Test message");
        assertEquals(true, apiResponse.isSuccess());
    }
}