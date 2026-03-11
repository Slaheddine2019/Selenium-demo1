package utils;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Setup extends BasePage {
// j'ai configuré tout ce qui va dérouler en utilisant les annotations de TestNG et la création des rapports
    public CommandsUtils commands;
    public static ExtentReports extent;
    public static ExtentTest logger;

    public Setup() throws IOException {
        super();
        commands = new CommandsUtils();
    }

    @BeforeSuite
    public void runBeforeSuite() {
        try {
            // Crée le dossier report si nécessaire
            File reportDir = new File("F:\\telechargement\\SeleniumTestNGExtentReports-master\\TestNGAutoDemo2026\\TestNGAutoDemo2026\\test-output");
            if (!reportDir.exists()) {
                reportDir.mkdirs();
            }

            // ExtentReports moderne avec SparkReporter
            ExtentSparkReporter spark = new ExtentSparkReporter(new File(reportDir, "index.html"));
            extent = new ExtentReports();
            extent.attachReporter(spark);

            // Informations sur le projet
            extent.setSystemInfo("ProjectName", "TestNGDemo");
            extent.setSystemInfo("Tester", "Slah Eddine Jeder");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @AfterSuite
    public void runAfterSuite() {
        if (extent != null) {
            extent.flush();
        }
        if (driver != null) {
           
        	driver.quit();
        }
        
    }

    @Parameters({ "browser" })
    @BeforeMethod
    public void setupTest(String browser, Method method) {
        try {
            // Crée un test ExtentReports pour cette méthode
            logger = extent.createTest(method.getName());

            // Initialisation du navigateur
            initialization(browser);
            driver.get(prop.getProperty("home.url"));
            driver.manage().window().maximize();
           

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @AfterMethod
    public void cleanTest(Method method, ITestResult result) throws IOException {
        try {
            

            if (result.getStatus() == ITestResult.SUCCESS) {
                logger.log(Status.PASS, "Test passed.");
               
                
            } else if (result.getStatus() == ITestResult.FAILURE) {
                logger.log(Status.FAIL, "Test failed.");
                logger.log(Status.FAIL, result.getThrowable());// c'est pour tracer l'erreur
                //prendre une capture d'ecran
                String screenshotPath = CommandsUtils.takesScreenShot(method.getName());
                if (screenshotPath != null) logger.addScreenCaptureFromPath(screenshotPath);

            } else if (result.getStatus() == ITestResult.SKIP) {
                logger.log(Status.SKIP, "Test skipped.");
            }
            } 

         finally {
            // Nettoyage du driver
            if (driver != null) {
              
                driver.close();
            }
        }
    }
}
