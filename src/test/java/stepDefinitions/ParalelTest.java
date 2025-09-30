package stepDefinitions;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import pages.AdminPages;

import java.net.MalformedURLException;
import java.net.URL;

public class ParalelTest {
    public static WebDriver driver;

    @Test
    public void TC_01() throws MalformedURLException {

        driver = new RemoteWebDriver(new URL("http://192.168.1.34:4444"), new ChromeOptions());

        // 2. AdminPages nesnesini, baslatilan bu driver ile olustur
        AdminPages adminPages = new AdminPages(driver);

        driver.get("https://qa.loyalfriendcare.com/en");



        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());

        // 3. AdminPages nesnesindeki elementi kullan
        adminPages.signInButton.click();




        driver.quit();


    }

    @Test
    public void TC_02() throws MalformedURLException {

        driver = new RemoteWebDriver(new URL("http://192.168.1.34:4444"), new FirefoxOptions());
// 2. AdminPages nesnesini, baslatilan bu driver ile olustur
        AdminPages adminPages = new AdminPages(driver);

        driver.get("https://qa.loyalfriendcare.com/en");



        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());

        // 3. AdminPages nesnesindeki elementi kullan
        adminPages.signInButton.click();




        driver.quit();

    }

    @Test
    public void TC_03() throws MalformedURLException {


        driver = new RemoteWebDriver(new URL("http://192.168.1.34:4444"), new EdgeOptions());
        // 2. AdminPages nesnesini, baslatilan bu driver ile olustur
        AdminPages adminPages = new AdminPages(driver);

        driver.get("https://qa.loyalfriendcare.com/en");



        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());

        // 3. AdminPages nesnesindeki elementi kullan
        adminPages.signInButton.click();




        driver.quit();

    }

    @Test
    public void TC_04() throws MalformedURLException {
        driver = new RemoteWebDriver(new URL("http://192.168.1.34:4444"), new InternetExplorerOptions());
        // 2. AdminPages nesnesini, baslatilan bu driver ile olustur
        AdminPages adminPages = new AdminPages(driver);

        driver.get("https://qa.loyalfriendcare.com/en");



        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());

        // 3. AdminPages nesnesindeki elementi kullan
        adminPages.signInButton.click();




        driver.quit();
    }

}
