package PAGES;

import io.restassured.response.Response;
import org.hamcrest.Matchers;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.io.File;
import java.io.FileReader;
import java.util.List;
import java.util.Properties;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchema;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.Matchers.*;

public class ProductPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private Properties p;

    public ProductPage(WebDriver driver,WebDriverWait wait){
        this.driver=driver;
        this.wait=wait;
        PageFactory.initElements(driver,this);
        try{
            this.p=new Properties();
            FileReader file=new FileReader("C:\\Users\\SARAN\\IdeaProjects\\qualityQuestTraining\\src\\main\\resources\\config.properties");
            this.p.load(file);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        driver.get(p.getProperty("store.url"));

    }

    @FindBy(xpath = "//p[normalize-space()='Medusa Sweatshirt']")
    WebElement SweatShirt;

    @FindBy(xpath = "//button[normalize-space()='Out of stock']")
    WebElement OutOfStock;

    @FindBy(xpath = "//button[normalize-space()='S']")
    WebElement smallSize;

    @FindBy(xpath = "//button[normalize-space()='Add to cart']")
    WebElement Addtocart;

    @FindBy(xpath = "//a[normalize-space()='Cart (1)']")
    WebElement cart;

    @FindBy(xpath = "//p[@data-testid=\"product-title\"]")
    List<WebElement> cart_ProductTtle;

    public void AddtocartDisabled(){
        SweatShirt.click();
        Assert.assertFalse(OutOfStock.isEnabled());


    }
    public void backendproductResponse(int statuscode, int expectedstatus,Response actualresponse, String productID){
        if(statuscode==200){
            actualresponse.then()
                    .statusCode(expectedstatus)

                    // Basic product fields
                    .body("product.id",          equalTo("prod_01KM889N987ZFWDGT2HRPZRPJH"))
                    .body("product.title",       equalTo("Medusa T-Shirt"))
                    .body("product.handle",      equalTo("t-shirt"))
                    .body("product.is_giftcard", equalTo(false))
                    .body("product.discountable",equalTo(true))
                    .body("product.thumbnail",   notNullValue())

                    // Options - Size and Color
                    .body("product.options",       hasSize(2))
                    .body("product.options.title", hasItems("Size", "Color"))

                    // Size values: S, M, L, XL
                    .body("product.options[0].values.value", hasItems("S", "M", "L", "XL"))

                    // Color values: Black, White
                    .body("product.options[1].values.value", hasItems("Black", "White"))

                    // Images - 4 images
                    .body("product.images",     hasSize(4))
                    .body("product.images.url", everyItem(notNullValue()))

                    // Variants - 8 total
                    .body("product.variants",       hasSize(8))
                    .body("product.variants.sku",   hasItems(
                            "SHIRT-S-BLACK", "SHIRT-S-WHITE",
                            "SHIRT-M-BLACK", "SHIRT-M-WHITE",
                            "SHIRT-L-BLACK", "SHIRT-L-WHITE",
                            "SHIRT-XL-BLACK","SHIRT-XL-WHITE"
                    ))
                    .body("product.variants.allow_backorder", everyItem(equalTo(false)))
                    .body("product.variants.manage_inventory", everyItem(equalTo(true)));

            actualresponse.then().assertThat().body(matchesJsonSchema(new File(System.getProperty("user.dir") + "\\src\\test\\java\\SCHEMAS\\GetValidProduct.json")));
        }else {
            actualresponse.then().assertThat().statusCode(404)
                    .body("type", equalTo("not_found"))
                    .body("message",equalTo("Product with id: "+productID+" was not found"));

        }
    }

    public void AddToCartEnabled(){
        SweatShirt.click();
        smallSize.click();

        Assert.assertTrue(Addtocart.isEnabled(),"Addto cart is not active");

    }

    public void AddItemstocart_Verify()throws Exception{
        String productname=SweatShirt.getText().trim();
        SweatShirt.click();
        smallSize.click();
        Addtocart.click();

        cart.click();
        Thread.sleep(5000);
        boolean itemExist = false;

        for (WebElement x : cart_ProductTtle) {
            if (x.getText().trim().equalsIgnoreCase(productname.trim())) {
                itemExist = true;
                break;
            }
        }

        Assert.assertTrue(itemExist, "Product not found in cart: " + productname);

    }

}
