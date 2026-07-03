package com.example.registrationprofile;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.example.registrationprofile.dto.LoginRequest;
import com.example.registrationprofile.dto.UserProfileResponse;
import com.example.registrationprofile.entity.User;
import com.example.registrationprofile.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


class UserServiceTest {
        @Test
        void testRegisterValidInput() throws IOException {
            // Arrange
            MultipartFile image = new MockMultipartFile("image", "image.jpg", "image/jpeg", "image data".getBytes());
            String name = "John Doe";
            String email = "john.doe@example.com";
            String password = "password123";
            String dob = "1990-01-01";

            // Act
            userService.register(name, email, password, dob, image);

            // Assert
            verify(userRepository, times(1)).save(any(User.class));
        }

        @Test
        void testRegisterBlankName() throws IOException {
            // Arrange
            MultipartFile image = new MockMultipartFile("image", "image.jpg", "image/jpeg", "image data".getBytes());
            String name = "";
            String email = "john.doe@example.com";
            String password = "password123";
            String dob = "1990-01-01";

            // Act and Assert
            assertThrows(IllegalArgumentException.class, () -> userService.register(name, email, password, dob, image));
        }

        @Test
        void testRegisterBlankEmail() throws IOException {
            // Arrange
            MultipartFile image = new MockMultipartFile("image", "image.jpg", "image/jpeg", "image data".getBytes());
            String name = "John Doe";
            String email = "";
            String password = "password123";
            String dob = "1990-01-01";

            // Act and Assert
            assertThrows(IllegalArgumentException.class, () -> userService.register(name, email, password, dob, image));
        }

        @Test
        void testRegisterBlankPassword() throws IOException {
            // Arrange
            MultipartFile image = new MockMultipartFile("image", "image.jpg", "image/jpeg", "image data".getBytes());
            String name = "John Doe";
            String email = "john.doe@example.com";
            String password = "";
            String dob = "1990-01-01";

            // Act and Assert
            assertThrows(IllegalArgumentException.class, () -> userService.register(name, email, password, dob, image));
        }

        @Test
        void testRegisterBlankDob() throws IOException {
            // Arrange
            MultipartFile image = new MockMultipartFile("image", "image.jpg", "image/jpeg", "image data".getBytes());
            String name = "John Doe";
            String email = "john.doe@example.com";
            String password = "password123";
            String dob = "";

            // Act and Assert
            assertThrows(IllegalArgumentException.class, () -> userService.register(name, email, password, dob, image));
        }

        @Test
        void testRegisterNullImage() throws IOException {
            // Arrange
            MultipartFile image = null;
            String name = "John Doe";
            String email = "john.doe@example.com";
            String password = "password123";
            String dob = "1990-01-01";

            // Act and Assert
            assertThrows(IllegalArgumentException.class, () -> userService.register(name, email, password, dob, image));
        }

        @Test
        void testRegisterEmptyImage() throws IOException {
            // Arrange
            MultipartFile image = new MockMultipartFile("image", "", "", new byte[0]);
            String name = "John Doe";
            String email = "john.doe@example.com";
            String password = "password123";
            String dob = "1990-01-01";

            // Act and Assert
            assertThrows(IllegalArgumentException.class, () -> userService.register(name, email, password, dob, image));
        }

        @Test
        void testRegisterExistingEmail() throws IOException {
            // Arrange
            MultipartFile image = new MockMultipartFile("image", "image.jpg", "image/jpeg", "image data".getBytes());
            String name = "John Doe";
            String email = "john.doe@example.com";
            String password = "password123";
            String dob = "1990-01-01";
            when(userRepository.existsByEmail(email)).thenReturn(true);

            // Act and Assert
            assertThrows(IllegalArgumentException.class, () -> userService.register(name, email, password, dob, image));
        }

        @Test
        void testLoginValidInput() {
            // Arrange
            LoginRequest request = new LoginRequest("john.doe@example.com", "password123");
            User user = new User();
            user.setEmail("john.doe@example.com");
            user.setPassword("password123");
            when(userRepository.findByEmail(request.getEmail().trim().toLowerCase())).thenReturn(Optional.of(user));

            // Act
            UserProfileResponse response = userService.login(request);

            // Assert
            assertEquals(user.getEmail(), response.getEmail());
        }

        @Test
        void testLoginBlankEmail() {
            // Arrange
            LoginRequest request = new LoginRequest("", "password123");

            // Act and Assert
            assertThrows(IllegalArgumentException.class, () -> userService.login(request));
        }

        @Test
        void testLoginBlankPassword() {
            // Arrange
            LoginRequest request = new LoginRequest("john.doe@example.com", "");

            // Act and Assert
            assertThrows(IllegalArgumentException.class, () -> userService.login(request));
        }

        @Test
        void testLoginNullRequest() {
            // Act and Assert
            assertThrows(IllegalArgumentException.class, () -> userService.login(null));
        }

        @Test
        void testLoginInvalidEmail() {
            // Arrange
            LoginRequest request = new LoginRequest("john.doe@example.com", "password123");
            when(userRepository.findByEmail(request.getEmail().trim().toLowerCase())).thenReturn(Optional.empty());

            // Act and Assert
            assertThrows(IllegalArgumentException.class, () -> userService.login(request));
        }

        @Test
        void testLoginInvalidPassword() {
            // Arrange
            LoginRequest request = new LoginRequest("john.doe@example.com", "wrongpassword");
            User user = new User();
            user.setEmail("john.doe@example.com");
            user.setPassword("password123");
            when(userRepository.findByEmail(request.getEmail().trim().toLowerCase())).thenReturn(Optional.of(user));

            // Act and Assert
            assertThrows(IllegalArgumentException.class, () -> userService.login(request));
        }

        @Test
        void testGetProfileValidInput

}
