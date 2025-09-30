package manage;

import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import utilities.ConfigReader;

import java.net.MalformedURLException;
import java.net.URL;

public class GridDriverManage {


    static WebDriver driver;

    DesiredCapabilities capabilities = new DesiredCapabilities();

    public WebDriver setUpChromeDriver() {

        capabilities.setPlatform(Platform.ANY); // Platform secimi yaptik.
        capabilities.setBrowserName("chrome");  // Browser name secimi yaptik.
        capabilities.setVersion("140.0.7339.128"); // Browser version secimi yaptik.

        ChromeOptions chromeOptions = new ChromeOptions();  // Capabilitis'leri bir option'in icerisine koymak icin options objesi olusturduk.
        chromeOptions.addArguments("--start-maximized");
        chromeOptions.addArguments("--force-device-scale-factor=1"); // Ölçeklendirmeyi 100% yapar
        chromeOptions.addArguments("--high-dpi-support=1"); // Yüksek DPI desteği
        chromeOptions.merge(capabilities);

        try {
            driver = new RemoteWebDriver( new URL(ConfigReader.getProperty("remoteUrl", "chrome")), chromeOptions);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }

        return driver;
    }


    public WebDriver setUpFirefoxDriver() {

        capabilities.setPlatform(Platform.ANY); // Platform secimi yaptik.
        capabilities.setBrowserName("firefox");  // Browser name secimi yaptik.
        capabilities.setVersion("142.0.1"); // Browser version secimi yaptik.

        FirefoxOptions firefoxOptions = new FirefoxOptions();
        firefoxOptions.addArguments("--start-maximized");
        // Firefox için ölçeklendirme ayarı
        firefoxOptions.addArguments("--dpi=96"); // Standart DPI değeri
        firefoxOptions.merge(capabilities);

        try {
            driver = new RemoteWebDriver( new URL(ConfigReader.getProperty("remoteUrl", "chrome")), firefoxOptions);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }

        return driver;
    }


    public WebDriver setUpEdgeDriver() {

        capabilities.setPlatform(Platform.ANY); // Platform secimi yaptik.
        capabilities.setBrowserName("edge");  // Browser name secimi yaptik.
        capabilities.setVersion("140.0.3485.54"); // Browser version secimi yaptik.

        EdgeOptions edgeOptions = new EdgeOptions();
        edgeOptions.addArguments("--start-maximized");
        edgeOptions.addArguments("--force-device-scale-factor=1"); // Ölçeklendirmeyi 100% yapar
        edgeOptions.addArguments("--high-dpi-support=1");
        edgeOptions.merge(capabilities);

        try {
            driver = new RemoteWebDriver( new URL(ConfigReader.getProperty("remoteUrl", "chrome")), edgeOptions);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }

        return driver;
    }

    public WebDriver setUpOperaDriver() {
        capabilities.setPlatform(Platform.ANY);
        capabilities.setBrowserName("chrome"); // Opera için chrome kullan

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--start-maximized");
        chromeOptions.addArguments("--force-device-scale-factor=1"); // Ölçeklendirmeyi 100% yapar
        chromeOptions.addArguments("--high-dpi-support=1"); // Yüksek DPI desteği

        // Opera'nın yürütülebilir dosya yolunu belirt (Opsiyonel, gerekliyse)
        // chromeOptions.setBinary("C:\\Program Files\\Opera\\launcher.exe");

        chromeOptions.merge(capabilities);

        try {
            driver = new RemoteWebDriver(new URL(ConfigReader.getProperty("remoteUrl", "chrome")), chromeOptions);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
        return driver;
    }


    public WebDriver setUpIEDriver() {

        capabilities.setPlatform(Platform.ANY); // Platform secimi yaptik.
        capabilities.setBrowserName("internetExplorer");  // Browser name secimi yaptik.
        // capabilities.setVersion(""); // Browser version secimi yapmadik.

        InternetExplorerOptions ieOptions = new InternetExplorerOptions();
        ieOptions.merge(capabilities);

        try {
            driver = new RemoteWebDriver( new URL(ConfigReader.getProperty("remoteUrl", "chrome")), ieOptions);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }

        return driver;
    }

}