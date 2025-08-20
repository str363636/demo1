package utilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import org.openqa.selenium.By;
public class LinkValidator{ 


    public static void main(String[] args) {
//    	Broken link: https://rewinhealth.com/for-providers-2/ - Response code: 404
//    		Broken link: https://in.linkedin.com/company/rewin-health - Response code: 999
//    		Broken link: http://virtualclinic.rewinhealth.com/ - Response code: 405

        // Initialize WebDriver
    	WebDriverManager.chromedriver().setup();
    	ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        // Navigate to the target webpage
        driver.get("https://rewinhealth.com/");
 //       driver.get("https://app.rewinhealth.com/#/doctor/dashboard");
 //       driver.get("https://app.rewinhealth.com/#/login");
        
        

        // Retrieve all anchor elements
        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total links found: " + links.size());

        // Iterate through each link
        for (WebElement link : links) {
            String url = link.getAttribute("href");

            // Skip if href is null or empty
            if (url == null || url.isEmpty()) {
                System.out.println("Empty or null href found.");
                continue;
            }

            // Skip non-HTTP/HTTPS links
            if (!url.startsWith("http")) {
                System.out.println("Skipping non-HTTP link: " + url);
                continue;
            }

            try {
                // Establish HTTP connection
                HttpURLConnection connection = (HttpURLConnection) (new URL(url).openConnection());
                connection.setRequestMethod("HEAD");
                connection.connect();

                int responseCode = connection.getResponseCode();

                // Check response code
                if (responseCode >= 400) {
                    System.out.println("Broken link: " + url + " - Response code: " + responseCode);
                } else {
                    System.out.println("Valid link: " + url + " - Response code: " + responseCode);
                }

            } catch (Exception e) {
                System.out.println("Exception while checking link: " + url + " - Message: " + e.getMessage());
            }
        }

        // Close the browser
        driver.quit();
    }
}



