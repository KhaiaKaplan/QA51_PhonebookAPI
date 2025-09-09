package com.phonebook.tests;

import com.phonebook.core.TestBase;
import com.phonebook.dto.UpdateContactDto;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import static com.phonebook.data.ObjectsData.auth;
import static io.restassured.RestAssured.given;
import static org.hamcrest.core.StringContains.containsString;


public class UpdateContactTests extends TestBase {

    String token;

    @BeforeMethod
    public void preRequest() {
        token = given()
                .contentType(ContentType.JSON)
                .body(auth)
                .when()
                .post("user/login/usernamepassword")
                .then().statusCode(200)
                .extract().path("token");
    }

    @Test
    public void updateContactSuccessTest() {
        String contactId = given()
                .header(AUTH, token)
                .when()
                .get("contacts")
                .then()
                .statusCode(200)
                .extract().path("contacts[0].id");


        given()
                .header(AUTH, token)
                .contentType(ContentType.JSON)
                .body(UpdateContactDto.builder()
                        .id(contactId)
                        .name("Oliver")
                        .lastName("Kan")
                        .email("kan@gm.com")
                        .phone("010101010101")
                        .address("Berlin")
                        .description("goalkeeper")
                        .build())
                .when()
                .put("contacts")
                .then()
                .statusCode(200)
                .body("message", containsString("Contact was updated"));
    }
}


