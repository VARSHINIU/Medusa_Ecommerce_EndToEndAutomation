package TESTS;

import API.BackendAPIs;
import BASE.BaseTest;
import DATAPROVIDER.DataProviders;
import PAGES.ProductPage;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class Products extends BaseTest {
    public ProductPage ProductPOM;


    @Test(dataProvider = "BackendGetSingleProductData",dataProviderClass = DataProviders.class)
    public  void OutOfStockDisability(String productID,int expectedStatuscode) throws Exception{
        //Frontend
        ProductPOM =new ProductPage(driver,wait);
        ProductPOM.AddtocartDisabled();

        //Backend
        Response response= BackendAPIs.getSingleProduct(productID);
        ProductPOM.backendproductResponse(response.getStatusCode(),expectedStatuscode,response,productID);

    }

    @Test
    public void AddtocartActive(){
        ProductPOM =new ProductPage(driver,wait);
        ProductPOM.AddToCartEnabled();
    }

    @Test
    public void AddItemtocart_Validation()throws  Exception{
        ProductPOM =new ProductPage(driver,wait);
        ProductPOM.AddItemstocart_Verify();
    }
}
