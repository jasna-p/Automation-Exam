package pagepckg;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Pageclass {
	WebDriver driver;
	Actions act;
	
@FindBy(xpath="//*[@id=\"menu-item-1128\"]/a")
WebElement findacourse;
@FindBy(xpath="//*[@id=\"menu-item-567\"]/a")
WebElement studyabroad;
@FindBy(xpath="//*[@id=\"menu-item-1004\"]/a")
WebElement germany;
@FindBy(xpath="//*[@id=\"menu-item-122\"]/a")
WebElement contact;
@FindBy(xpath="/html/body/div[1]/div[3]/div[7]/div/div/a")
WebElement enquiry;
@FindBy(name="cname")
WebElement yourname;
@FindBy(name="cemail")
WebElement email;
@FindBy(name="cphonenumber")
WebElement phno;
@FindBy(name="csubject")
WebElement subject;
@FindBy(xpath="//*[@id=\"wpcf7-f1147-o1\"]/form/div[4]/p/span/textarea")
WebElement message;
@FindBy(xpath="//*[@id=\"wpcf7-f1147-o1\"]/form/div[5]/input")
WebElement submit;








  public Pageclass(WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver, this);
	act = new Actions(driver);
	
 }
 


public void getTitle() {
	String Title = driver.getTitle();
	System.out.println("Title of the Application is "+Title);
}

public void findAcourse() {
	findacourse.click();

}
public void screenshot() throws IOException {
	  File c = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	  FileHandler.copy(c,new File("./Screenshot/SantaMonicaExam.png")); 
	  System.out.println("Screenshot saved.");  
}

public void searchProgram() {
	String originalWindow = driver.getWindowHandle();
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(driver -> driver.getWindowHandles().size() > 1);
	for(String handle:driver.getWindowHandles()) {
		if (!handle.equals(originalWindow)) {
            driver.switchTo().window(handle);
            break;
        }
	}
	
	String page = driver.getPageSource();
	if(page.contains("Search Program")) {
		System.out.println("The text is present");
	}
	else {
		System.out.println("The text is not present");
	}
	try {
		screenshot();
	}catch(IOException e) {
		System.out.println("Screenshot failed "+e.getMessage());
	}
	driver.close();
	driver.switchTo().window(originalWindow);
	
}
public void studyAbroad() {
	act.moveToElement(studyabroad).perform();
	germany.click();
	
}

public void enquireNow() {
	JavascriptExecutor js = (JavascriptExecutor)driver;
	js.executeScript("window.scrollBy(0,1000)","");
	  if(enquiry.isDisplayed()) {
		  System.out.println("Enquire Now button is present");
		  
	  }
	  else {
		  System.out.println("Enquire Now button is not present");
	  }
}

public void contactUs() {
	JavascriptExecutor js = (JavascriptExecutor)driver;
	js.executeScript("window.scrollBy(0,2000)","");
	contact.click();
	
}
public void formSubmit() {
	JavascriptExecutor js = (JavascriptExecutor)driver;
	  js.executeScript("window.scrollBy(0,250)",""); 
	  yourname.sendKeys("Abc");
	  email.sendKeys("abc@yopmail.com");
	  phno.sendKeys("1234567890");
	  subject.sendKeys("Enquiry");
	  message.sendKeys("Hi");
	  submit.click();
}


}
