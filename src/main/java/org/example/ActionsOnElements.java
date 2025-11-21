package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ActionsOnElements {

    public static void main(String[] args){

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        WebDriver driver = new ChromeDriver(options);
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        System.out.println(driver.getTitle());

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        By firstRadioButton = By.xpath("//*[@id=\"radio-btn-example\"]/fieldset/label[1]/input");
        By secondRadioButton = By.xpath("//*[@id=\"radio-btn-example\"]/fieldset/label[2]/input");
        By thirdRadioButton = By.xpath("//*[@id=\"radio-btn-example\"]/fieldset/label[3]/input");

        WebElement clickRadioButton = wait.until(ExpectedConditions.visibilityOfElementLocated(secondRadioButton));
        clickRadioButton.click();
        System.out.println("Second Radio button clicked");

        By radioButtons = By.xpath("//*[@id=\"radio-btn-example\"]/fieldset/label/input");
        List<WebElement> buttons = driver.findElements(radioButtons);

        buttons.get(0).click();
        buttons.get(1).click();
        buttons.get(2).click();
        System.out.println("All radio buttons clicked");

        driver.quit();
    }
}
