package com.automatizacion.pages;

import org.apache.commons.io.FileUtils;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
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

  public void select(By locator, By listaLocator, String text){
    WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(locator));
    dropdown.click();
    wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(listaLocator));

    List<WebElement> opciones = driver.findElements(listaLocator);

    boolean opcionEncontrada = false;
    for(WebElement opcion : opciones){
      if(opcion.getText().equalsIgnoreCase(text)){
        opcion.click();
        opcionEncontrada = true;
        break;
      }
    }

    if(!opcionEncontrada){
      throw new RuntimeException("La opción " + text + " no fue encontrada");
    }
  }

  public void selectInputOptions(By locator, String option){
    List<WebElement> labels = driver.findElements(locator);
    boolean click = false;
    String formatGender = option.trim().toLowerCase();
    for(WebElement label : labels){
      String formatLabel = label.getText().trim().toLowerCase();
      if(formatLabel.equals(formatGender)){
        String forAttribute = label.getAttribute("for");
        if(forAttribute != null){
          WebElement input = driver.findElement(By.id(forAttribute));
          if(!input.isSelected()){
            label.click();
          }
          click = true;
          break;
        }
      }
    }

    if(!click){
      System.out.println("No se encontró la opción: " + option);
    }
  }

  public void selectDatePicker(By locator, By classNameLocatorYear, By classNamelocatorMonth, By classNameLocatorsDay, String year, String month, String dayMonth){
    // Da clic y abre el calendario
    driver.findElement(locator).click();

    // Realiza la selección del año
    WebElement yearSelection = driver.findElement(classNameLocatorYear);
    Select selectYear = new Select(yearSelection);
    selectYear.selectByVisibleText(year);

    // Realiza la selección del mes
    WebElement monthSelection = driver.findElement(classNamelocatorMonth);
    Select selectMonth = new Select(monthSelection);
    selectMonth.selectByVisibleText(month);

    // Realiza la selección del día
    List<WebElement> days = driver.findElements(classNameLocatorsDay);
    for (WebElement day : days){
      if(day.getText().equals(dayMonth) && day.isDisplayed()){
        day.click();
        break;
      }
    }
  }

  public void scrollDown(Integer space){
    ((JavascriptExecutor) driver).executeScript("window.scrollTo(0," + space +");");
  }

  public void assertEquals(By locator, String valor){
    WebElement element = driver.findElement(locator);
    String elementoValidar = element.getText().trim().toLowerCase();
    String formatValor = valor.trim().toLowerCase();

    Assert.assertEquals(elementoValidar, formatValor);
  }

  public void notEquals(By locator, String valor){
    WebElement element = driver.findElement(locator);
    String elementoValidar = element.getText().trim().toLowerCase();
    String formatValor = valor.trim().toLowerCase();

    Assert.assertNotEquals(elementoValidar, formatValor);
  }

  public void borderColorField(By locator, String color){
    WebElement element = driver.findElement(locator);
    String borderColor = element.getCssValue("border-color");

    if(borderColor.equals(color)){
      System.out.println("El campo es obligatorio");
    }
  }

  public void screenShot() {
    TakesScreenshot ts = (TakesScreenshot) driver;
    File src = ts.getScreenshotAs(OutputType.FILE);
    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd-HHmmss");
    String time = dateFormat.format(new Date());
    try {
      FileUtils.copyFile(src, new File("screenshots/Screenshot-" + time + ".png"));
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }
}
