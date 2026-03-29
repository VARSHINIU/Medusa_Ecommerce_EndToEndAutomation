package BASE;

import io.restassured.RestAssured;


public class BaseURL {

    public BaseURL(){
        RestAssured.baseURI="http://localhost:9000";

    }
}
