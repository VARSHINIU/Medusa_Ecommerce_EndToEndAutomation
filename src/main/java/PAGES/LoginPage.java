package PAGES;

import DATABASE_QUERIES.Queries;
import UTILS.JavaScriptExecutorMethods;
import io.restassured.response.Response;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchema;
import  static org.hamcrest.CoreMatchers.equalTo;

import java.io.File;
import java.io.FileReader;
import java.util.Properties;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private Properties p;

    public LoginPage(WebDriver driver,WebDriverWait wait){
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
        driver.get(p.getProperty("login.url"));

    }
    @FindBy(xpath="//p[@class='text-center text-base-regular text-ui-fg-base mb-8']")
    WebElement Heading;

    @FindBy(xpath = "//input[@title='Enter a valid email address.']")
    WebElement email_input;

    @FindBy(xpath = "//input[@name='password']")
    WebElement password_input;

    @FindBy(xpath = "//button[normalize-space()='Sign in']")
    WebElement signin;

    @FindBy(xpath = "//a[contains(text(),'Profile')]")
    WebElement profileButton;

    @FindBy(xpath="//span[normalize-space()='Error: Invalid email or password']")
    WebElement invalidUser;

    public void URL_UI_validation(){
        Assert.assertEquals(driver.getCurrentUrl(),p.getProperty("login.url"));
        Assert.assertEquals(Heading.getText(),"Sign in to access an enhanced shopping experience.");
        Assert.assertTrue(Heading.isDisplayed());

    }

    public void Login_functionality(String email, String password,String message){
        this.wait.until(ExpectedConditions.visibilityOf(email_input));
        email_input.clear();
        email_input.sendKeys(email);

        this.wait.until(ExpectedConditions.visibilityOf(password_input));
        password_input.clear();
        password_input.sendKeys(password);

        signin.click();
        JavaScriptExecutorMethods js=new JavaScriptExecutorMethods(driver);

        if(message.equals("SUCCESS")){
            Assert.assertTrue(profileButton.isDisplayed(),"profile button is not visible for success regstration");
        }else{
            if(email.trim().isEmpty()){
                String errorMessage=js.getValidationMessage(email_input);
                Assert.assertEquals(errorMessage,message);
            }else if (password.trim().isEmpty()){
                String errorMessage=js.getValidationMessage(password_input);
                Assert.assertEquals(errorMessage,message);
            } else   {
                Assert.assertEquals(invalidUser.getText(),message);
                Assert.assertTrue(invalidUser.isDisplayed());
            }
        }
    }

    public void Backend_Login_functionality(String email, String password, String expectedresponse, Response actualResponse){
        actualResponse.then().log().ifError();
        if(expectedresponse.equals("TOKEN")){
            actualResponse.then().assertThat().body(matchesJsonSchema(new File(System.getProperty("user.dir") + "\\src\\test\\java\\SCHEMAS\\ValidUserLogin.json")));
        }
        else {
            actualResponse.then()
                    .statusCode(401)
                    .body("message", equalTo(expectedresponse));
             actualResponse.then().assertThat().body(matchesJsonSchema(new File(System.getProperty("user.dir") + "\\src\\test\\java\\SCHEMAS\\invalidUserLogin.json")));

            }
        }


    public  void Database_userExists(String email,int statuscode){
        boolean userExists = Queries.isUserExists(email);
        if(statuscode==200){
          Assert.assertTrue(userExists);
        }

    }

    public void Login(){
        email_input.sendKeys(p.getProperty("login.email"));
        password_input.sendKeys("login.password");
        signin.click();

    }

}
