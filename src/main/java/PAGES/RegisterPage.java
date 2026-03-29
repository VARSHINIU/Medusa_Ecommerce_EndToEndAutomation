package PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import UTILS.JavaScriptExecutorMethods;
import java.io.FileReader;
import java.util.Properties;

public class RegisterPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private Properties p;

    public RegisterPage(WebDriver driver,WebDriverWait wait){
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
        joinUs_register_button.click();
    }

    @FindBy(xpath = "//button[normalize-space()='Join us']")
    WebElement joinUs_register_button;

    @FindBy(xpath = "//input[@name='first_name']")
    WebElement firstname_input;

    @FindBy(xpath = "//input[@name='last_name']")
    WebElement lastname_input;

    @FindBy(xpath = "//input[@name='email']")
    WebElement email_input;

    @FindBy(xpath = "//input[@name='phone']")
    WebElement phone_input;

    @FindBy(xpath = "//input[@name='password']")
    WebElement password_input;

    @FindBy(xpath = "//button[normalize-space()='Join']")
    WebElement join_button;

    @FindBy(xpath = "//a[contains(text(),'Profile')]")
    WebElement profileButton;

    @FindBy(xpath = "//span[normalize-space()='Error: Identity with email already exists']")
    WebElement error_alreadyUser;


    public void  register_URL_Validation(){
        Assert.assertEquals(driver.getCurrentUrl(),p.getProperty("login.url"));
    }

    public void  registration_functionality(String firstname, String lastname, String email, String phone, String password,String expectedmessage){

        this.wait.until(ExpectedConditions.visibilityOf(firstname_input));
        firstname_input.clear();
        firstname_input.sendKeys(firstname);

        this.wait.until(ExpectedConditions.visibilityOf(lastname_input));
        lastname_input.clear();
        lastname_input.sendKeys(lastname);

        this.wait.until(ExpectedConditions.visibilityOf(email_input));
        email_input.clear();
        email_input.sendKeys(email);

        this.wait.until(ExpectedConditions.visibilityOf(phone_input));
        phone_input.clear();
        phone_input.sendKeys(phone);

        this.wait.until(ExpectedConditions.visibilityOf(password_input));
        password_input.clear();
        password_input.sendKeys(password);

        join_button.click();
        JavaScriptExecutorMethods js=new JavaScriptExecutorMethods(driver);

        if(expectedmessage.equals("SUCCESS")){
            Assert.assertTrue(profileButton.isDisplayed(),"profile button is not visible for success regstration");
        }else{
            if(firstname.trim().isEmpty()){
                    String errorMessage=js.getValidationMessage(firstname_input);
                    Assert.assertEquals(errorMessage,expectedmessage);
            } else if (lastname.trim().isEmpty()) {
                String errorMessage=js.getValidationMessage(lastname_input);
                Assert.assertEquals(errorMessage,expectedmessage);

            }
            else if (email.trim().isEmpty()) {
                String errorMessage=js.getValidationMessage(email_input);
                Assert.assertEquals(errorMessage,expectedmessage);
            }else if (phone.trim().isEmpty()) {
                String errorMessage=js.getValidationMessage(password_input);
                Assert.assertEquals(errorMessage,expectedmessage);
            }else if (password.trim().isEmpty()) {
                String errorMessage=js.getValidationMessage(password_input);
                Assert.assertEquals(errorMessage,expectedmessage);
            } else if (email.equals("hello")) {
                String errorMessage=js.getValidationMessage(email_input);
                Assert.assertEquals(errorMessage,expectedmessage);
            }else if(password.equals("123")) {
                String errorMessage=js.getValidationMessage(password_input);
                Assert.assertEquals(errorMessage,expectedmessage);
            }
            else if(email.equals("john@gmail.com")) {
                Assert.assertTrue(error_alreadyUser.isDisplayed(),"Error message "+expectedmessage+"is not visible");
            }
        }


    }
}
