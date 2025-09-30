package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import manage.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import utilities.ConfigReader;

public class Hooks {

    @Before
    public void setUp() {
        String browser = System.getProperty("browser", ConfigReader.getProperty("browser", "chrome"));
        boolean isRemote = Boolean.parseBoolean(System.getProperty("isRemote", ConfigReader.getProperty("isRemote", "false")));
        WebDriver driver = DriverFactory.getDriver(browser, isRemote);
        // Driver artık ThreadLocal'da saklanıyor, burada local değişkene atama yapmaya gerek yok
    }

    @After
    public void tearDown(Scenario scenario) {
        WebDriver driver = DriverFactory.getDriver();

        if (scenario.isFailed() && driver != null) {
            // Senaryo başarısız olduğunda ekran görüntüsü al
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", scenario.getName());
        }

        // Driver'ı kapat
        DriverFactory.closeDriver();
    }
}