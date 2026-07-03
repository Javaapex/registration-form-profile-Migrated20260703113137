import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import io.restassured.http.ContentType;
import java.io.File;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class GeneratedRestAssuredFunctionalTest {
    private static final String BASE_URL = System.getenv().getOrDefault("BASE_URL", "http://localhost:50320");

    @Test
    void testRegisterUserWithValidData() {
        String email = "functional_test_" + System.currentTimeMillis() + "@example.com";
        given()
                .baseUri(BASE_URL)
                .contentType(ContentType.MULTIPART)
                .multiPart("name", "John Doe")
                .multiPart("email", email)
                .multiPart("password", "password123")
                .multiPart("dob", "1990-01-01")
                .multiPart("image", new File("src/test/resources/test-image.jpg"))
        .when()
                .post("/api/users/register")
        .then()
                .statusCode(201)
                .body("success", equalTo(true))
                .body("message", equalTo("User registered successfully"));
    }

    @Test
    void testRegisterUserWithMissingFields() {
        given()
                .baseUri(BASE_URL)
                .contentType(ContentType.MULTIPART)
                .multiPart("name", "John Doe")
                .multiPart("email", "john@example.com")
                .multiPart("password", "password123")
        .when()
                .post("/api/users/register")
        .then()
                .statusCode(400);
    }

    @Test
    void testRegisterUserWithInvalidEmail() {
        given()
                .baseUri(BASE_URL)
                .contentType(ContentType.MULTIPART)
                .multiPart("name", "John Doe")
                .multiPart("email", "invalid-email")
                .multiPart("password", "password123")
                .multiPart("dob", "1990-01-01")
                .multiPart("image", new File("src/test/resources/test-image.jpg"))
        .when()
                .post("/api/users/register")
        .then()
                .statusCode(400);
    }

    @Test
    void testLoginUserWithValidCredentials() {
        String email = "functional_test_" + System.currentTimeMillis() + "@example.com";
        given()
                .baseUri(BASE_URL)
                .contentType(ContentType.MULTIPART)
                .multiPart("name", "John Doe")
                .multiPart("email", email)
                .multiPart("password", "password123")
                .multiPart("dob", "1990-01-01")
                .multiPart("image", new File("src/test/resources/test-image.jpg"))
        .when()
                .post("/api/users/register")
        .then()
                .statusCode(201);

        given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .body("{\"email\":\"" + email + "\",\"password\":\"password123\"}")
        .when()
                .post("/api/users/login")
        .then()
                .statusCode(200)
                .body("employeeId", notNullValue())
                .body("name", equalTo("John Doe"))
                .body("email", equalTo(email))
                .body("dob", equalTo("1990-01-01"))
                .body("imageUrl", notNullValue());
    }

    @Test
    void testLoginUserWithInvalidCredentials() {
        given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .body("{\"email\":\"invalid-email\",\"password\":\"password123\"}")
        .when()
                .post("/api/users/login")
        .then()
                .statusCode(401);
    }

    @Test
    void testGetUserProfile() {
        String email = "functional_test_" + System.currentTimeMillis() + "@example.com";
        given()
                .baseUri(BASE_URL)
                .contentType(ContentType.MULTIPART)
                .multiPart("name", "John Doe")
                .multiPart("email", email)
                .multiPart("password", "password123")
                .multiPart("dob", "1990-01-01")
                .multiPart("image", new File("src/test/resources/test-image.jpg"))
        .when()
                .post("/api/users/register")
        .then()
                .statusCode(201);

        given()
                .baseUri(BASE_URL)
        .when()
                .get("/api/users/profile/" + email)
        .then()
                .statusCode(200)
                .body("employeeId", notNullValue())
                .body("name", equalTo("John Doe"))
                .body("email", equalTo(email))
                .body("dob", equalTo("1990-01-01"))
                .body("imageUrl", notNullValue());
    }

    @Test
    void testGetUserColleagues() {
        String email = "functional_test_" + System.currentTimeMillis() + "@example.com";
        given()
                .baseUri(BASE_URL)
                .contentType(ContentType.MULTIPART)
                .multiPart("name", "John Doe")
                .multiPart("email", email)
                .multiPart("password", "password123")
                .multiPart("dob", "1990-01-01")
                .multiPart("image", new File("src/test/resources/test-image.jpg"))
        .when()
                .post("/api/users/register")
        .then()
                .statusCode(201);

        given()
                .baseUri(BASE_URL)
        .when()
                .get("/api/users/colleagues/" + email)
        .then()
                .statusCode(200)
                .body(notNullValue());
    }
}