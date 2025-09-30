package utilities;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class Driver {

    private static ThreadLocal<WebDriver> driverPool = new ThreadLocal<>();

    private Driver() {
        // Singleton pattern
    }

    public static WebDriver getDriver() {
        if (driverPool.get() == null) {
            String browser = ConfigReader.getProperty("browser", "chrome");
            boolean isRemote = Boolean.parseBoolean(ConfigReader.getProperty("isRemote", "false"));

            try {
                if (isRemote) {
                    // === SELENIUM GRID İÇİN UZAK BAĞLANTI ===
                    String remoteUrl = ConfigReader.getProperty("remoteUrl");
                    if (remoteUrl == null || remoteUrl.trim().isEmpty()) {
                        throw new RuntimeException("remoteUrl konfigürasyonu bulunamadı veya boş! Lütfen config.properties dosyasında remoteUrl değerini kontrol edin.");
                    }

                    URL remoteUrlObject;
                    try {
                        remoteUrlObject = new URL(remoteUrl);
                    } catch (MalformedURLException e) {
                        throw new RuntimeException("Grid URL formatı hatalı: " + remoteUrl, e);
                    }

                    Capabilities capabilities;

                    // === Tarayıcıya göre doğru Options nesnesini oluşturma ===
                    switch (browser.toLowerCase()) {
                        case "firefox":
                            capabilities = new FirefoxOptions();
                            break;
                        case "edge":
                            capabilities = new EdgeOptions();
                            break;
                        case "chrome":
                        default: // "chrome" veya tanımsız
                            capabilities = new ChromeOptions();
                            break;
                    }

                    driverPool.set(new RemoteWebDriver(remoteUrlObject, capabilities));
                } else {
                    // === YEREL (LOCAL) ÇALIŞTIRMA İÇİN ===
                    switch (browser.toLowerCase()) {
                        case "firefox":
                            WebDriverManager.firefoxdriver().setup();
                            FirefoxOptions firefoxOptions = new FirefoxOptions();
                            firefoxOptions.addPreference("layout.css.devPixelsPerPx", "1.0");
                            driverPool.set(new FirefoxDriver(firefoxOptions));
                            break;
                        case "edge":
                            WebDriverManager.edgedriver().setup();
                            EdgeOptions edgeOptions = new EdgeOptions();
                            driverPool.set(new EdgeDriver(edgeOptions));
                            break;
                        case "chrome":
                        default: // "chrome" veya tanımsız
                            WebDriverManager.chromedriver().setup();
                            ChromeOptions options = new ChromeOptions();
                            options.addArguments("--disable-search-engine-choice-screen");
                            options.addArguments("--force-device-scale-factor=1.0");
                            options.addArguments("--start-maximized");
                            options.addArguments("--disable-extensions");
                            options.addArguments("--disable-notifications");
                            options.addArguments("--disable-popup-blocking");
                            driverPool.set(new ChromeDriver(options));
                            break;
                    }
                }
            } catch (Exception e) {
                throw new RuntimeException("WebDriver başlatılamadı: " + e.getMessage(), e);
            }

            // Null kontrolü
            WebDriver driver = driverPool.get();
            if (driver != null) {
                driver.manage().window().maximize();
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
            } else {
                throw new RuntimeException("WebDriver başlatılamadı - null değer döndü!");
            }
        }
        return driverPool.get();
    }

    public static void closeDriver() {
        WebDriver driver = driverPool.get();
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
                System.err.println("Driver kapatılırken hata oluştu: " + e.getMessage());
            } finally {
                driverPool.remove();
            }
        }
    }
}