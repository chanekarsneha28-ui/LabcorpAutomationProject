
package steps;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.cucumber.java.After;
public class LabcorpSteps {
 WebDriver driver;
 WebDriverWait wait;
 String parentWindow;
 @Given("user opens Labcorp website")
 public void openSite(){
   WebDriverManager.chromedriver().setup();
   driver=new ChromeDriver();
   wait=new WebDriverWait(driver, Duration.ofSeconds(20));
   driver.manage().window().maximize();
   driver.get("https://www.labcorp.com");
   wait.until(ExpectedConditions.elementToBeClickable(By.id("onetrust-accept-btn-handler"))).click();
 }

 @When("user navigates to Careers")
 public void careers(){
   wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Careers"))).click();
 }

 @When("user searches for QA Compliance Auditor")
 public void search(){
   wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("typehead"))).sendKeys("QA Compliance Auditor");
   wait.until(ExpectedConditions.elementToBeClickable(By.id("ph-search-backdrop"))).click();
 }

 @When("user opens the QA Compliance Auditor job")
 public void openJob() {

     WebElement jobLink = wait.until(
             ExpectedConditions.elementToBeClickable(
                     By.cssSelector("a[data-ph-at-id='job-link']")
             ));

     ((JavascriptExecutor) driver)
             .executeScript("arguments[0].scrollIntoView(true);", jobLink);

     jobLink.click();
 }

 @Then("verify job title location and job id")
 public void verifyJob(){
   Assert.assertTrue(driver.getPageSource().contains("QA Compliance Auditor"));
   Assert.assertTrue(driver.getPageSource().contains("Singapore, Singapore"));
   Assert.assertTrue(driver.getPageSource().contains("2612055"));
 }

 @Then("verify additional job details")
 public void verifyExtra(){

     Assert.assertTrue(driver.getPageSource().contains("Regulatory/Compliance"));
     Assert.assertTrue(driver.getPageSource().contains("Full-Time"));
     Assert.assertTrue(driver.getPageSource().contains("Apply Now"));
 }

 @When("user clicks Apply Now")
 public void apply() {

     String originalWindow = driver.getWindowHandle();
     parentWindow = driver.getWindowHandle();
     WebElement applyBtn = wait.until(
             ExpectedConditions.elementToBeClickable(
                     By.xpath("//a[@data-ph-at-id='apply-link']")
             ));

     ((JavascriptExecutor) driver)
             .executeScript("arguments[0].click();", applyBtn);

     wait.until(driver -> driver.getWindowHandles().size() > 1);

     for (String windowHandle : driver.getWindowHandles()) {
         if (!windowHandle.equals(originalWindow)) {
             driver.switchTo().window(windowHandle);
             break;
         }
     }

     try {
         WebElement acceptCookies =
                 new WebDriverWait(driver, Duration.ofSeconds(20))
                         .until(ExpectedConditions.elementToBeClickable(
                                 By.cssSelector("button[data-automation-id='legalNoticeAcceptButton']")));

         acceptCookies.click();
     } catch (Exception e) {
         System.out.println("Cookie popup not displayed");
     }
 }
 
 @Then("verify apply page details")
 public void verifyApply(){

     Assert.assertTrue(driver.getCurrentUrl().contains("apply"));
     Assert.assertTrue(driver.getPageSource().contains("QA Compliance Auditor"));
     Assert.assertTrue(driver.getPageSource().contains("Singapore"));
 }

 @Then("user returns to Careers Home")
 public void home(){

     driver.close();

     driver.switchTo().window(parentWindow);

     Assert.assertTrue(driver.getPageSource().contains("Careers"));
 }
 @After
 public void tearDown() {
     if(driver != null) {
         driver.quit();
     }
 }
}
