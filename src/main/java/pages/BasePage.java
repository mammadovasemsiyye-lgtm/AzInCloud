package pages;

import config.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

public class BasePage {
    public WebDriver driver;
    public JavascriptExecutor js;
    private String mainWindowHandle;

    public BasePage() {
        this.driver = WebDriverManager.getChromeDriver();
        this.js = (JavascriptExecutor) driver;
        this.mainWindowHandle = driver.getWindowHandle();//coxlu tablara kecib sonra evvelki tablara qayitmaq
        PageFactory.initElements(driver, this);
    }

    public void fillFieldAndEnter(WebElement element, String text) {
        element.clear();
        element.sendKeys(text);
        element.sendKeys(Keys.RETURN);
    }

    public void waitAndClick(WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.visibilityOf(element));

            element.click();
        } catch (RuntimeException e) {
            System.out.println("Element not found: " + e.getMessage());
        }
    }

    public void scrollToElement(WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.visibilityOf(element));
            js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
        } catch (Exception e) {
            throw e;
        }
    }

    public void switchToNewTab() {
        Set<String> windowHandles = driver.getWindowHandles();
        for (String handle : windowHandles) {
            if (!handle.equals(mainWindowHandle)) {
                driver.switchTo().window(handle);  // Yeni pəncərəyə keçid
                return;
            }
        }
        throw new RuntimeException("Yeni sekme bulunamadı!");
    }

    public void switchToOriginalTab() {
        driver.switchTo().window(mainWindowHandle);  // Əsas pəncərəyə qayıt
    }

    public void goToHomePage() {
        driver.get("https://azincloud.az");
    }

    public void closeNewTabAndReturn() {
        Set<String> windowHandles = driver.getWindowHandles();
        for (String handle : windowHandles) {
            if (!handle.equals(mainWindowHandle)) {
                driver.switchTo().window(handle);
                driver.close();
                driver.switchTo().window(mainWindowHandle);
                return;
            }
        }
        throw new RuntimeException("Yeni sekme bulunamadı!");
    }


    public void scrollToBottom() {
        js.executeScript("window.scrollTo(20, document.body.scrollHeight);");
    }

    public void waitOneSeconds() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void closeBrowser() {
        WebDriverManager.quitDriver();  //
    }

    public void switchToNewTabAndCloseOriginal() {
        String originalHandle = driver.getWindowHandle();
        Set<String> allHandles = driver.getWindowHandles();

        if (allHandles.size() > 1) {
            for (String handle : allHandles) {
                if (!handle.equals(originalHandle)) {
                    driver.switchTo().window(handle);

                    driver.switchTo().window(originalHandle).close();

                    driver.switchTo().window(handle);
                    break;
                }
            }
        } else {
            System.out.println("Yeni tab tapılmadı!");
        }
    }

    public String waitAndGetText(WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(element));
            return element.getText();
        } catch (RuntimeException e) {
            System.out.println("Element not found or not visible: " + e.getMessage());
            return null;
        }
    }
    public void waitOneSecond() {
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
    }



}