package LetShop.TestComponent;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.maven.archetypes.SeleniumFrameworkdesign.Shopping_LoginPage;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class BaseTest {
    public WebDriver driver;
    public Shopping_LoginPage s1;

    public WebDriver initializeDriver() throws IOException {
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "\\src\\test\\java\\LetShop\\Resources\\GlobalData.properties");
        prop.load(fis);

        String browserName = prop.getProperty("browser");
        if (browserName.equalsIgnoreCase("chrome")) {
        	ChromeOptions options=new ChromeOptions();
            WebDriverManager.chromedriver().setup();
            if(browserName.contains("headless")) {
            options.addArguments("headless");}
            driver = new ChromeDriver(options);
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().window().maximize();
        return driver;
    }

	public List<HashMap<String, String>> getJsonDataToMap(String FilePath) throws IOException
{
		//Json to String
		 String jsonContent = FileUtils.readFileToString(
		            new File(FilePath),
		            StandardCharsets.UTF_8
		    );

ObjectMapper mapper=new ObjectMapper();
//String to HashMap
List<HashMap<String, String>> data =
mapper.readValue(
        jsonContent,
        new TypeReference<List<HashMap<String, String>>>() {}
        
);
return data;
}
public String getScreenshot(String testCaseName,WebDriver driver) throws IOException
{
	TakesScreenshot ts=(TakesScreenshot)driver;
	File source=ts.getScreenshotAs(OutputType.FILE);
	//FileUtils.copyFileToDirectory(file, new File( "C:/Users/sebastian's/OneDrive/Pictures/Screenshotselenium/screenshot.png"));
	File file=new File(System.getProperty("user.dir") + "//reports//"+testCaseName+".png");
	FileUtils.copyFile(source, file);
	return System.getProperty("user.dir") + "//reports//"+testCaseName+".png" ;
	}
	@BeforeMethod

    public Shopping_LoginPage launchPage() throws IOException {
        driver = initializeDriver();
        s1 = new Shopping_LoginPage(driver);
        s1.goTo();
        return s1;
    }
}
