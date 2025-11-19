import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
public class Main {
    public static void main(String[] args) {
        // Signing in by diffrent users
        for (int i = 0; i < 6; i++) {
            System.setProperty("webdriver.Edge.driver", "drivers/msedgedriver.exe");
            WebDriver driver = new EdgeDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            driver.get("https://www.saucedemo.com/");
            String user = afun(i);
            //login
            int check = login(driver,user);
            if (check == 1 ) {
                //check the number of products
                System.out.println("You are now in the home page");
                //check the packages
                checkpack(wait, driver);
                //check the "add to cart "button
                check_add_and_remove_but(driver, wait);
                //check the Facebook & Twitter & Linkedin
                FTL(driver);
                System.out.println("\nThis program is made by Eng Abanoub & Eng Rana");
                }
            driver.quit();}}
    public static void checksend (WebDriver driver,String id, String key){
        WebElement user_nameBox = driver.findElement(By.id(id));
        user_nameBox.sendKeys(key);
    }
    public static void checkclick (WebDriver driver,String id){
        WebElement nameBox = driver.findElement(By.cssSelector(id));
        nameBox.click();

    }
    public static void checkpack (WebDriverWait wait,WebDriver driver){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_list")));
        int sum = 0;
        for (int i = 0; i < 6; i++) {
            String id = String.format("item_%d_img_link", i);
            int img = checkimg(driver, id);
            if (img == 1){sum++;}}
        if (sum == 6){System.out.println("all products are found👌👌👌\n" );}
        else { System.out.printf(" %d of products are missing 😥😥😥\n" , 6 - sum ) ; }
    }
    public static String afun (int i){
        String[] user_name = {
                "standard_user",
                "locked_out_user",
                "problem_user",
                "performance_glitch_user",
                "error_user",
                "visual_user" ,
                "Fake_User"};
        String name = user_name[i];
        System.out.println("Using this User :" +name);
        return name ;
    }
    public static void check_add_and_remove_but(WebDriver driver, WebDriverWait wait) {
        String[] items = {
                "sauce-labs-backpack",
                "sauce-labs-bike-light",
                "sauce-labs-bolt-t-shirt",
                "sauce-labs-fleece-jacket",
                "sauce-labs-onesie",
                "test.allthethings()-t-shirt-(red)"};
        for (int i = 0; i < items.length; i++) {
            String id = "add-to-cart-" + items[i];
            try {
                int valueb ;
                try{
                    valueb = checkcartvalue(driver);
                }catch (Exception e){valueb = 0;}
                WebElement addButton = wait.until(ExpectedConditions.elementToBeClickable(By.id(id)));
                addButton.click();
                int value = checkcartvalue(driver);
                if (value == valueb + 1) {
                    System.out.println("Add Button " + items[i] + " is working");
                } else {
                    System.out.println("Add Button " + items[i] + " is not working");
                }
            } catch (Exception e) {
                System.out.println("Add Button " + items[i] + "is not found");}}for (int i = 0; i < items.length; i++) {
            String id = "remove-" + items[i];
            try {
                WebElement addButton = wait.until(ExpectedConditions.elementToBeClickable(By.id(id)));
                int valueb ;
                try{
                     valueb = checkcartvalue(driver);
                }catch (Exception e){valueb = 0;}

                addButton.click();
                int valuea = checkcartvalue(driver);
                if (valuea == valueb - 1) {
                    System.out.println("remove Button " + items[i] + " is working");
                } else {
                    System.out.println("remove Button " + items[i] + " is not working");
                }
            } catch (Exception e) {
                System.out.println("Button " + items[i] + "is not found");}}
}
    public static int checkcartvalue (WebDriver driver){
        WebElement cartCounter = driver.findElement(By.cssSelector("span.shopping_cart_badge[data-test='shopping-cart-badge']"));
        return Integer.parseInt(cartCounter.getText());}
    public static int login (WebDriver driver,String user){
        String linkB = gurl(driver);
        checksend(driver,"user-name",user);
        checksend(driver,"password","secret_sauce");
        checkclick(driver, "[data-test='login-button']");
        String linkA = gurl(driver);
        int ch = checktof(linkA,linkB);
        if (ch == 0){System.out.println("Login Successful");return 1 ;}
        else {System.out.println("Login Failed");return 0;}
    }
    public static int checkimg (WebDriver driver,String id){
        List<WebElement> images = driver.findElements(By.id(id));
        if (!images.isEmpty() && images.get(0).isDisplayed()) {return 1;}
        else {return 0;}}
    public static String gurl (WebDriver driver){
        return driver.getCurrentUrl();
    }
    public static void FTL (WebDriver driver){
        checkbtm(driver, "[data-test='social-facebook']");
        System.out.print("Facebook Buttom");
        checkbtm(driver, "[data-test='social-twitter']");
        System.out.print("Twitter Buttom");
        checkbtm(driver, "[data-test='social-linkedin']");
        System.out.print("Linked in Buttom");
    }
    public static int checktof (String linkA,String linkB){
        if(linkA.equals(linkB)){return 1;}
        else {return 0;}}
    public static void checkbtm(WebDriver driver, String id) {
        String linka = gurl(driver);
         checkclick(driver, id);
    try {
        Thread.sleep(3000);
    } catch (InterruptedException e) {
        e.printStackTrace();
    }
    String mainTab = driver.getWindowHandle();
    for (String tab : driver.getWindowHandles()) {
        if (!tab.equals(mainTab)) {
            driver.switchTo().window(tab);
            break;
        }
    }
    String linkb = gurl(driver);
    int a = checktof(linka, linkb);
    if (a == 1) {System.out.println("test Fail");}
    else {System.out.println("Test success");}
    driver.close();
    driver.switchTo().window(mainTab);}}



