package AmazonAssesment;


	import java.time.Duration;
	import java.util.List;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;

	import io.github.bonigarcia.wdm.WebDriverManager;

	public class AmazonWatchAssesment {

	    public static void main(String[] args) throws InterruptedException {

	        WebDriverManager.chromedriver().setup();
	        WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	        try {

	            // Open Amazon India
	            driver.get("https://www.amazon.in");

	            // Search Wrist Watches
	            driver.findElement(By.id("twotabsearchtextbox"))
	                    .sendKeys("Wrist Watches");

	            driver.findElement(By.id("nav-search-submit-button"))
	                    .click();

	            Thread.sleep(3000);

	            // Apply Filters
	            clickFilter(driver, "Analogue");
	            Thread.sleep(2000);

	            clickFilter(driver, "Leather");
	            Thread.sleep(2000);

	            clickFilter(driver, "Titan");
	            Thread.sleep(2000);

	            clickFilter(driver, "25% Off or more");
	            Thread.sleep(3000);

	            // Price Filter
	            try {

	                WebElement minPrice = wait.until(
	                        ExpectedConditions.visibilityOfElementLocated(By.id("low-price")));

	                minPrice.clear();
	                minPrice.sendKeys("4000");

	                WebElement maxPrice = driver.findElement(By.id("high-price"));
	                maxPrice.clear();
	                maxPrice.sendKeys("8000");

	                driver.findElement(By.xpath("//input[@type='submit']"))
	                        .click();

	                Thread.sleep(5000);

	            } catch (Exception e) {
	                System.out.println("Price filter could not be applied directly.");
	                e.printStackTrace();
	            }

	            // First Product
	            List<WebElement> products = driver.findElements(
	                    By.xpath("//div[@data-component-type='s-search-result']"));

	            if (products.size() > 0) {

	                WebElement firstProduct = products.get(0);

	                String price = "Not Available";
	                String mrp = "Not Available";
	                String discount = "Not Available";

	                try {
	                    price = firstProduct.findElement(
	                            By.xpath(".//span[@class='a-price-whole']"))
	                            .getText();
	                } catch (Exception ignored) {
	                }

	                try {
	                    mrp = firstProduct.findElement(
	                            By.xpath(".//span[contains(@class,'a-price a-text-price')]//span[@class='a-offscreen']"))
	                            .getText();
	                } catch (Exception ignored) {
	                }

	                try {
	                    discount = firstProduct.findElement(
	                            By.xpath(".//span[contains(text(),'%')]"))
	                            .getText();
	                } catch (Exception ignored) {
	                }

	                System.out.println("================================");
	                System.out.println("First Product Details");
	                System.out.println("================================");
	                System.out.println("Price    : ₹" + price);
	                System.out.println("MRP      : " + mrp);
	                System.out.println("Discount : " + discount);

	            } else {
	                System.out.println("No products found.");
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        } finally {

	            Thread.sleep(3000);
	            driver.quit();
	           
	        }
	    }

	    public static void clickFilter(WebDriver driver, String filterText) {

	        try {

	            WebElement filter = driver.findElement(
	                    By.xpath("//span[contains(text(),'" + filterText + "')]"));

	            filter.click();

	        } catch (Exception e) {
	            System.out.println("Filter not found: " + filterText);
	            
	        }
	    }
	}

