package TESTS;

import BASE.BaseTest;
import PAGES.RegisterPage;
import org.testng.annotations.Test;
import  DATAPROVIDER.DataProviders;


public class Registration extends BaseTest {
    private RegisterPage RegisterPOM;

    @Test
    public void Registeration_URL_Validation(){
        RegisterPOM=new RegisterPage(driver, wait);
        RegisterPOM.register_URL_Validation();
    }

    @Test(dataProvider ="Register_data",dataProviderClass = DataProviders.class)
    public void RegistrationFunctionality(String firstname,String lastname, String email, String phone, String password, String message){
        RegisterPOM=new RegisterPage(driver, wait);
        RegisterPOM.registration_functionality(firstname,lastname,email,phone,password,message);
    }
}
