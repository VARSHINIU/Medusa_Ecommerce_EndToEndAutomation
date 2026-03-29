package TESTS;

import BASE.BaseTest;
import PAGES.LoginPage;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import  DATAPROVIDER.DataProviders;
import API.BackendAPIs;

public class Login extends BaseTest {
    private LoginPage LoginPOM;

    @Test
    public void LoginURL_UI_Validation(){
        LoginPOM=new LoginPage(driver,wait);
        LoginPOM.URL_UI_validation();
    }

    @Test(dataProvider = "Login_data",dataProviderClass = DataProviders.class)
    public void Login_Functionality(String email, String password, String message,String Backend_email, String backend_password,String expected_response){
       //frontend
        LoginPOM=new LoginPage(driver,wait);
        LoginPOM.Login_functionality(email,password,message);

        //backend
        Response response=BackendAPIs.userlogin(Backend_email,backend_password);
        LoginPOM.Backend_Login_functionality(Backend_email,backend_password,expected_response,response);

        //database
        LoginPOM.Database_userExists(email,response.getStatusCode());

    }
}
