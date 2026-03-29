package BASE;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import java.time.Duration;

public class BaseTest {
    public static WebDriver driver;
    public static WebDriverWait wait;

   @Parameters({"browser"})
    @BeforeMethod
    public  static void Setup(String browser){
        if(browser.equalsIgnoreCase("chrome")){
            System.setProperty("webdriver.chrome.driver","C:\\Users\\SARAN\\IdeaProjects\\qualityQuestTraining\\Drivers\\chromedriver_145.exe");
             driver=new ChromeDriver();

        }else if(browser.equalsIgnoreCase("edge")){
            System.setProperty("webdriver.edge.driver","C:\\Users\\SARAN\\IdeaProjects\\qualityQuestTraining\\Drivers\\msedgedriver.exe");
             driver=new EdgeDriver();

        }else {
            throw new Error("No suitable driver for : " + browser);
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        wait=new WebDriverWait(driver,Duration.ofSeconds(20));
    }

    @AfterMethod
    public void TearDown() throws InterruptedException{
        Thread.sleep(5000);
        driver.quit();
    }
}
