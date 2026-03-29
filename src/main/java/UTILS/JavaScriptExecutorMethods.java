package UTILS;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v142.page.model.WebAppManifest;

public class JavaScriptExecutorMethods {
    public WebDriver driver;

    public JavaScriptExecutorMethods(WebDriver driver){
        this.driver=driver;

    }

    public String getValidationMessage(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        return (String) js.executeScript("return arguments[0].validationMessage;", element);
    }
}
