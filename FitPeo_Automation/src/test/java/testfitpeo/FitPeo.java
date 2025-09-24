package testfitpeo;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FitPeo {

	public static void main(String[] args) throws InterruptedException 
	{
		 ChromeOptions options = new ChromeOptions();
		 options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
		 
		 
		 
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://fitpeo.com/revenue-calculator");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//div[@id='hubspot-messages-iframe-container']//iframe")));
		
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button[aria-label='Close']")));
		element.click();
	   driver.switchTo().defaultContent();
	     
	  driver.findElement(By.xpath("//button[contains(text(), 'Decline')]")).click();
	  
	  JavascriptExecutor js = (JavascriptExecutor)driver;
	  WebElement sliderelement = driver.findElement(By.xpath("//div[@class='MuiBox-root css-rfiegf']/p"));
	  js.executeScript("arguments[0].scrollIntoView();", sliderelement);
	  

	// STEP 0: Setup - Locate the elements
	  WebElement sliderInput = driver.findElement(By.xpath("//input[@type='range' and @min='0' and @max='2000']"));
	  WebElement inputBox = driver.findElement(By.xpath("//input[@type='number' and @min='0' and @max='2000']"));


	  // ✅ STEP 1: Move slider to 843 using React-safe method
	  int sliderTargetValue = 843;
	  js.executeScript("""
	    const slider = arguments[0];
	    const value = arguments[1];
	    const setter = Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, 'value').set;
	    setter.call(slider, value);
	    slider.dispatchEvent(new Event('input', { bubbles: true }));
	    slider.dispatchEvent(new Event('change', { bubbles: true }));
	  """, sliderInput, String.valueOf(sliderTargetValue));

	  // Optional: short wait to let UI update
	  Thread.sleep(500);

	  // ✅ STEP 2: Clear the input box
	  inputBox.clear();

	  int newInputValue = 600;
	  js.executeScript("""
	    const input = arguments[0];
	    const value = arguments[1];

	    const nativeInputValueSetter = Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, 'value').set;
	    nativeInputValueSetter.call(input, value);

	    input.dispatchEvent(new Event('input', { bubbles: true }));
	    input.dispatchEvent(new Event('change', { bubbles: true }));
	  """, inputBox, String.valueOf(newInputValue));
	  

	  List<WebElement> cptLabels = driver.findElements(By.xpath("//div[contains(@class,'css-1eynrej')]//p[contains(text(),'CPT-')]"));
	  List<WebElement> checkboxes = driver.findElements(By.xpath("//div[contains(@class,'css-1eynrej')]//input[@type='checkbox']"));

	  List<String> requiredCPTs = Arrays.asList("CPT-99091", "CPT-99453", "CPT-99454", "CPT-99474");

	  for (int i = 0; i < cptLabels.size(); i++) {
	      String code = cptLabels.get(i).getText().trim();
	      if (requiredCPTs.contains(code)) {
	          WebElement checkbox = checkboxes.get(i);
	          
	          // Scroll checkbox into view (if not visible)
	          ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth'});", checkbox);

	          if (!checkbox.isSelected()) {
	              checkbox.click();
	              System.out.println("✅ Selected: " + code);
	          }
	      }
	  }
	  
	  String expectedvalue = "$110700";
	  WebElement actualValue = driver.findElement(By.xpath("//div[@class='MuiBox-root css-rfiegf']//p[4]/p"));
     System.out.println("Total Recurring Reimbursement: " + actualValue.getText());
     String actualValue1 = actualValue.toString();
      if (actualValue1.equals(expectedvalue)) {
		System.out.println("Pass");
	}
      else {
		System.out.println("No Pass");
	}

	

	

		
	

        
	
		
      

	}

}
