import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CromeTest {

    public static void main(String[] args) {

        // 1. Provide dependency libraries from Maven Repository (MVN repo)
        // 2. Create driver instance
        WebDriver driver = new ChromeDriver();// driver instance created

        // Provide the url
        driver.get("https://qa.koel.app");

    }
}
