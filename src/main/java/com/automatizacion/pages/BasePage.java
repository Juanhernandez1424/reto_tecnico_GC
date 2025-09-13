package com.automatizacion.pages;

import org.apache.commons.io.FileUtils;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;

public class BasePage {
  protected WebDriver driver;
  private WebDriverWait wait;

  // Inicialización del driver
  public BasePage(WebDriver driver){
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
  }

  // Método para navegar por url
  public void navigateTo(String url){
    driver.get(url);
  }

  // Obtener un texto
  public String getText(By locator){
    return driver.findElement(locator).getText();
  }

  // Dar click a un elemento
  public void click(By locator){
    driver.findElement(locator).click();
  }

  // Escribir un valor en un campo
  public void input(By locator, String text){
    WebElement element = driver.findElement(locator);
    element.clear();
    element.sendKeys(text);
  }

  // Dar clic a Enter
  public void enter(By locator){
    driver.findElement(locator).sendKeys(Keys.ENTER);
  }

  // Verificar un elemento visible
  public boolean visibleElement(By locator){
    try{
      return driver.findElement(locator).isDisplayed();
    } catch (NoSuchElementException e){
      return false;
    }
  }

  // Esperar a que un elemento sea clickeable
  public void waitElementToBeClickable(By locator, Integer seconds){
    new WebDriverWait(driver, Duration.ofSeconds(seconds))
            .until(ExpectedConditions.elementToBeClickable(locator));
  }

  // Esperar a que un elemento sea visible
  public void waitElementVisible(By locator, Integer seconds){
    new WebDriverWait(driver, Duration.ofSeconds(seconds))
            .until(ExpectedConditions.visibilityOfElementLocated(locator));
  }

  public boolean assertEquals(By locator, String valor){
    WebElement element = driver.findElement(locator);
    String elementoValidar = element.getText().trim().toLowerCase();
    String formatValor = valor.trim().toLowerCase();

    Assert.assertEquals(elementoValidar, formatValor);
    return true;
  }

  public void screenShot() {
    TakesScreenshot ts = (TakesScreenshot) driver;
    File src = ts.getScreenshotAs(OutputType.FILE);
    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd-HHmmss");
    String time = dateFormat.format(new Date());
    try {
      FileUtils.copyFile(src, new File("evidencias/Screenshot-" + time + ".png"));
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }
}
