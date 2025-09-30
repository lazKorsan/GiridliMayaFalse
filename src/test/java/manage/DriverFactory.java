package manage;

import org.openqa.selenium.WebDriver;
import utilities.Driver;

public class DriverFactory {

    public static WebDriver getDriver(String browser, boolean isRemote) {
        // Bu metod Driver sınıfındaki getDriver() metodunu çağırmalı
        // Eğer Driver sınıfınız browser ve isRemote parametrelerini almıyorsa,
        // bu parametreleri System property olarak set edebilirsiniz
        System.setProperty("browser", browser);
        System.setProperty("isRemote", String.valueOf(isRemote));

        return Driver.getDriver();
    }

    public static WebDriver getDriver() {
        return Driver.getDriver();
    }

    public static void closeDriver() {
        Driver.closeDriver();
    }
}