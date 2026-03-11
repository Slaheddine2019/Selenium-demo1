package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BasePage { 
// Page de base pour charger les variables de fichiers .properties à utiliser +initialisation de browser

    public static WebDriver driver;
    public static Properties prop;

    public BasePage() throws IOException {
    	// ce constructor pemet de charger tous les variables à utiliser 
        prop = new Properties();

        FileInputStream fis = new FileInputStream("src/main/java/configs/config.properties");
        prop.load(fis);
    }

    // ================= BROWSER INITIALIZATION =================
    public static void initialization(String browser) {

        if (browser.equalsIgnoreCase("chrome")) {

            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();

        } else if (browser.equalsIgnoreCase("firefox")) {

            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();

        } else {
            throw new RuntimeException("Browser not supported: " + browser);//En cas d'erreur affiche dans la console browser non supporté et le browser
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

  

}
