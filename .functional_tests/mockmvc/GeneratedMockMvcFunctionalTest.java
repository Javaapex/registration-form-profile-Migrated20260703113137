import com.example.registrationprofile.dto.ApiResponse;
import com.example.registrationprofile.dto.LoginRequest;
import com.example.registrationprofile.dto.UserProfileResponse;
import com.example.registrationprofile.entity.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.io.IOException;
import java.time.LocalDate;
import java.util.UUID;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class GeneratedMockMvcFunctionalTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private String email;

    @BeforeEach
    void setup() {
        email = "functional_test_" + System.currentTimeMillis() + "@example.com";
    }

    @Test
    void testRegister() throws Exception {
        MockMultipartFile image = new MockMultipartFile("image", "image.jpg", "image/jpeg", "image data".getBytes());
        mockMvc.perform(MockMvcRequestBuilders.multipart("/api/users/register")
                .file(image)
                .param("name", "John Doe")
                .param("email", email)
                .param("password", "password123")
                .param("dob", "1990-01-01"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("User registered successfully"));
    }

    @Test
    void testRegisterInvalidInput() throws Exception {
        MockMultipartFile image = new MockMultipartFile("image", "image.jpg", "image/jpeg", "image data".getBytes());
        mockMvc.perform(MockMvcRequestBuilders.multipart("/api/users/register")
                .file(image)
                .param("name", "")
                .param("email", email)
                .param("password", "password123")
                .param("dob", "1990-01-01"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testLogin() throws Exception {
        MockMultipartFile image = new MockMultipartFile("image", "image.jpg", "image/jpeg", "image data".getBytes());
        mockMvc.perform(MockMvcRequestBuilders.multipart("/api/users/register")
                .file(image)
                .param("name", "John Doe")
                .param("email", email)
                .param("password", "password123")
                .param("dob", "1990-01-01"))
                .andExpect(status().isCreated());

        LoginRequest request = new LoginRequest();
        request.setEmail(email);
        request.setPassword("password123");
        mockMvc.perform(MockMvcRequestBuilders.post("/api/users/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.employeeId").isNumber())
                .andExpect(jsonPath("$.name").value("John Doe"))
                .andExpect(jsonPath("$.email").value(email))
                .andExpect(jsonPath("$.dob").value("1990-01-01"))
                .andExpect(jsonPath("$.imageUrl").isString());
    }

    @Test
    void testLoginInvalidInput() throws Exception {
        LoginRequest request = new LoginRequest();
        request.setEmail(email);
        request.setPassword("");
        mockMvc.perform(MockMvcRequestBuilders.post("/api/users/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void testGetProfile() throws Exception {
        MockMultipartFile image = new MockMultipartFile("image", "image.jpg", "image/jpeg", "image data".getBytes());
        mockMvc.perform(MockMvcRequestBuilders.multipart("/api/users/register")
                .file(image)
                .param("name", "John Doe")
                .param("email", email)
                .param("password", "password123")
                .param("dob", "1990-01-01"))
                .andExpect(status().isCreated());

        mockMvc.perform(MockMvcRequestBuilders.get("/api/users/profile/" + email))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.employeeId").isNumber())
                .andExpect(jsonPath("$.name").value("John Doe"))
                .andExpect(jsonPath("$.email").value(email))
                .andExpect(jsonPath("$.dob").value("1990-01-01"))
                .andExpect(jsonPath("$.imageUrl").isString());
    }

    @Test
    void testGetColleagues() throws Exception {
        MockMultipartFile image = new MockMultipartFile("image", "image.jpg", "image/jpeg", "image data".getBytes());
        mockMvc.perform(MockMvcRequestBuilders.multipart("/api/users/register")
                .file(image)
                .param("name", "John Doe")
                .param("email", email)
                .param("password", "password123")
                .param("dob", "1990-01-01"))
                .andExpect(status().isCreated());

        mockMvc.perform(MockMvcRequestBuilders.get("/api/users/colleagues/" + email))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }
}