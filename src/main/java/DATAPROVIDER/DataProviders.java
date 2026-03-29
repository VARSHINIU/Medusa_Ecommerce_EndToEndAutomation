package DATAPROVIDER;

import UTILS.RandomUtils;
import org.testng.annotations.DataProvider;

public class DataProviders {

    public static String firstname = RandomUtils.getFirstName();
    public static String lastName = RandomUtils.getLastName();
    public static String email = RandomUtils.getEmail();
    public static String validemail = "john@gmail.com";
    public static String validPassword = "12345";

    @DataProvider(name = "Register_data")
    public static Object[][] registerData() {
        return new Object[][]{
                {"", "", "", "", "", "Please fill out this field."},//empty
                {firstname, "", "", "", "", "Please fill out this field."},//firstname only
                {firstname, lastName, "", "", "", "Please fill out this field."},//fisrt and last name only
                {firstname, lastName, email, "", "", "Please fill out this field."},//expect phone nad password
                {firstname, lastName, email, "1234567890", "", "Please fill out this field."},// without password
                {firstname, lastName, email, "", "test2123", "SUCCESS"},//only with minimal required fields
                {firstname, lastName, RandomUtils.getEmail(), "1234567890", "test@123", "SUCCESS"},//valid uuser creation
                {firstname, lastName, "hello", "1234567890", "test@123", "Please include an '@' in the email address. 'hello' is missing an '@'."},//invalid email
                {firstname, lastName, RandomUtils.getEmail(), "1234567890", "123", "Please include  numbers and special char"},//minimal password
                {"john", "j", "john@gmail.com", "1234567890", "12345", "Error: Identity with email already exists"}//already existed user

        };
    }

    @DataProvider(name = "Login_data")
    public static Object[][] LoginData() {
        return new Object[][]{
                {"", "", "Please fill out this field.", "", "", "Password should be a string"},//empty
                {validemail, "", "Please fill out this field.", validemail, "", "Password should be a string"},//only email
                {"", validPassword, "Please fill out this field.", "", validPassword, "Email should be a string"},//only password
                {"invaliduser@gmail.com", "1234", "Error: Invalid email or password", "invaliduser@gmail", "1234", "Invalid email or password"},//invalid email
                {validemail, validPassword, "SUCCESS", validemail, validPassword, "TOKEN"}//valid cred
        };
    }

    @DataProvider(name = "BackendGetSingleProductData")
    public static Object[][] BackendGetSingleProductData() {
        return new Object[][]{
                {"prod_01KM889N987ZFWDGT2HRPZRPJH",200 },
                {"invalidproductID",404}
        };
    }
}
