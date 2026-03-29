package API;

import BASE.BaseURL;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class BackendAPIs {

    public static BaseURL url;
    public static Properties p;

    // Load properties file (STATIC)
    public static void loadProperties() throws Exception {
        if (p == null) {
            p = new Properties();
            FileReader file = new FileReader(
                    System.getProperty("user.dir") + "\\src\\main\\resources\\config.properties");
            p.load(file);
        }
    }

    // USER LOGIN
    public static Response userlogin(String email, String password) {
        url = new BaseURL();

        Map<String, Object> body = new HashMap<>();
        body.put("email", email);
        body.put("password", password);

        return RestAssured
                .given()
                .contentType("application/json")
                .body(body)
                .when()
                .post("/auth/customer/emailpass");
    }

    // GET ALL PRODUCTS
    public static Response ListOfProducts() throws Exception {
        url = new BaseURL();
        loadProperties();

        return RestAssured
                .given()
                .contentType("application/json")
                .header("x-publishable-api-key", p.getProperty("backend.api"))
                .when()
                .get("/store/products");
    }

    // GET SINGLE PRODUCT
    public static Response getSingleProduct(String productId) throws Exception {
        url = new BaseURL();
        loadProperties();

        return RestAssured
                .given()
                .contentType("application/json")
                .header("x-publishable-api-key", p.getProperty("backend.api"))
                .when()
                .get("/store/products/" + productId);
    }
}