package PAGES;

import DATABASE_QUERIES.Queries;
import io.restassured.response.Response;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Properties;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchema;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.Matchers.*;

public class StorePage {
    private WebDriver driver;
    private WebDriverWait wait;
    private Properties p;

    public StorePage(WebDriver driver,WebDriverWait wait){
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

    @FindBy(xpath = "//div[@class=\"w-full\"]/ul/descendant::img")
    List<WebElement> product_images;

    @FindBy(xpath = "//p[@data-testid=\"product-title\"]")
    List<WebElement> product_title;

    @FindBy(xpath = "//p[@data-testid=\"price\"]")
    List<WebElement> product_prices;

    @FindBy(xpath = "//label[normalize-space()='Price: Low -> High']")
    WebElement LowToHighButton;

    @FindBy(xpath = "//label[normalize-space()='Price: High -> Low']")
    WebElement HighToLowButton;

    public  void URL_Validation(){
        Assert.assertEquals(driver.getCurrentUrl(),p.getProperty("store.url"));
    }

    public  void products_Visible(){
        Assert.assertEquals(product_images.size(),4);
        Assert.assertEquals(product_title.size(),4);
        Assert.assertEquals(product_prices.size(),4);

        for(WebElement x:product_images){
            Assert.assertTrue(x.isDisplayed());
            for (WebElement y:product_title){
                Assert.assertTrue(y.isDisplayed());
                for(WebElement z:product_prices){
                    Assert.assertTrue(z.isDisplayed());
                }
            }
        }
    }

    public void backendResponseValidation(Response actualresponse,int statuscode){
        actualresponse.then().log().ifError();
        if(statuscode==200){
            actualresponse.then()
                    .statusCode(200)

                    // Top-level fields
                    .body("count", equalTo(4))
                    .body("offset", equalTo(0))
                    .body("limit", equalTo(50))
                    .body("products", hasSize(4))

                    // Product titles exist
                    .body("products.title", hasItems(
                            "Medusa T-Shirt",
                            "Medusa Sweatshirt",
                            "Medusa Shorts",
                            "Medusa Sweatpants"
                    ))

                    // No product should be a gift card
                    .body("products.is_giftcard", everyItem(equalTo(false)))

                    // All products should be discountable
                    .body("products.discountable", everyItem(equalTo(true)))

                    // All products have thumbnails
                    .body("products.thumbnail", everyItem(notNullValue()))

                    // T-Shirt specific - has 2 options (Color + Size)
                    .body("products[0].title", equalTo("Medusa T-Shirt"))
                    .body("products[0].options", hasSize(2))
                    .body("products[0].options.title", hasItems("Color", "Size"))
                    .body("products[0].variants", hasSize(8))

                    // Sweatshirt specific - has 1 option (Size only)
                    .body("products[1].title", equalTo("Medusa Sweatshirt"))
                    .body("products[1].options", hasSize(1))
                    .body("products[1].variants", hasSize(4))

                    // Shorts specific
                    .body("products[2].title", equalTo("Medusa Shorts"))
                    .body("products[2].variants.sku", hasItems("SHORTS-S", "SHORTS-M", "SHORTS-L", "SHORTS-XL"))

                    // Sweatpants specific
                    .body("products[3].title", equalTo("Medusa Sweatpants"))
                    .body("products[3].variants.sku", hasItems("SWEATPANTS-S", "SWEATPANTS-M", "SWEATPANTS-L", "SWEATPANTS-XL"));
            actualresponse.then().assertThat().body(matchesJsonSchema(new File(System.getProperty("user.dir") + "\\src\\test\\java\\SCHEMAS\\ListProducts.json")));

        }else{
            throw new RuntimeException("List products backend response: "+statuscode);
        }
    }


    public void database_validation(int statuscode){
        for (WebElement x:product_title){
            String productname=x.getText();
            boolean ProductExists = Queries.GetProductsItem(productname);
            if(statuscode==200){
                Assert.assertTrue(ProductExists);
            }else{
                throw new RuntimeException(productname + "not existed in \'product table\' in the database");
            }
        }

    }


    public void LowToHighfunctionality(){
        LowToHighButton.click();

        List<Double> actualPrices = new ArrayList<>();
        for (WebElement x : product_prices) {
            String text = x.getText().replace("€", ""); // remove ₹, $, commas
            double value = Double.parseDouble(text);
            actualPrices.add(value);
        }

        List<Double> sortedPrices = new ArrayList<>(actualPrices);
        Collections.sort(sortedPrices);

        Assert.assertEquals(actualPrices, sortedPrices);
    }


    public void HighToLowFunctionality(){
        HighToLowButton.click();

        List<Double> actualPrices = new ArrayList<>();
        for (WebElement x : product_prices) {
            String text = x.getText().replace("€", ""); // remove ₹, $, commas
            double value = Double.parseDouble(text);
            actualPrices.add(value);
        }

        List<Double> sortedPrices = new ArrayList<>(actualPrices);
        Collections.sort(sortedPrices);
        Collections.reverse(sortedPrices);

        Assert.assertEquals(actualPrices, sortedPrices);
    }


}
