package TESTS;

import API.BackendAPIs;
import BASE.BaseTest;
import PAGES.StorePage;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class Store extends BaseTest {
    public  static StorePage storePOM;

    @Test
    public void Store_URL_Validation(){
        storePOM=new StorePage(driver,wait);
        storePOM.URL_Validation();
    }

    @Test
    public void products_In_store_visibility() throws Exception{
        //Frontend
        storePOM=new StorePage(driver,wait);
        storePOM.products_Visible();

        //Backend
        Response response= BackendAPIs.ListOfProducts();
        storePOM.backendResponseValidation(response,response.getStatusCode());

        //database
        storePOM.database_validation(response.getStatusCode());
    }

    @Test
    public void LowToHighFunctionality() {
        storePOM=new StorePage(driver,wait);
        storePOM.LowToHighfunctionality();
    }

    @Test
    public void HighToLowFunctionality() {
        storePOM=new StorePage(driver,wait);
        storePOM.HighToLowFunctionality();
    }


}
