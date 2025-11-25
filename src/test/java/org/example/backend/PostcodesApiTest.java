package org.example.backend;

import io.restassured.RestAssured;
import org.example.backend.pojo.ErrorResponse;
import org.example.backend.pojo.PostcodeResponse;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.AssertJUnit.assertEquals;

public class PostcodesApiTest {
    private static final String BASE_URL = "https://api.postcodes.io";


    @DataProvider(name = "validPostcodes")
    public Object[][] provideValidPostcodes() {
        return new Object[][] {
                {"M11 3FF", "England"},
                {"SW1A 1AA", "England"},
                {"EH1 1RE", "Scotland"},
                {"BT1 1AA", "Northern Ireland"},
                {"CF10 1AA", "Wales"}
        };
    }

    @DataProvider(name = "invalidPostCodes")
    public Object[][] provideInvalidPostCodes() {
        return new Object[][] {
                {"M113 FF"},
                {"SW1A1A A"},
                {"400609"}
        };
    }

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
    }

    @Test(dataProvider = "validPostcodes", description = "Get Postcode Success")
    public void getPostcodeSuccess(String postCode, String country) {
        //make GET request
        PostcodeResponse response = given()
                .when().get("/postcodes/{postcode}", postCode)
                .then().extract().as(PostcodeResponse.class);

        //assert response
        assertEquals("Status code is not the expected one !", 200, response.getStatus());
        assertEquals("Post Code returned is not the expected one !", postCode, response.getResult().getPostcode());
        assertEquals("Country returned is not the expected one !" , country, response.getResult().getCountry());
    }

    @Test(dataProvider = "invalidPostCodes", description = "Get Postcode Invalid Postcode")
    public void getPostcodeInvalid(String postCode) {
        //make GET request
        ErrorResponse response = given()
                .when().get("/postcodes/{postcode}", postCode)
                .then().extract().as(ErrorResponse.class);

        //assert error response
        assertEquals("Status code is not the expected one !", 404, response.getStatus());
        assertEquals("Country returned is not the expected one !" , "Invalid postcode", response.getError());
    }
}
