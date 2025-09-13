package com.automatizacion.locators.admin;

import org.openqa.selenium.By;

public class LocatorsHome {
  public By listaModulos = By.cssSelector("body > div.site-menubar > div > div.scrollable-container > div > ul");
  public By moduloSector = By.cssSelector("body > div.site-menubar > div > div.scrollable-container > div > ul > li:nth-child(3) > a");
  public By moduloTemas = By.cssSelector("body > div.site-menubar > div > div.scrollable-container > div > ul > li:nth-child(4) > a");
  public By moduloSubtemas = By.cssSelector("body > div.site-menubar > div > div.scrollable-container > div > ul > li:nth-child(5) > a");
  public By moduloPreguntas = By.cssSelector("body > div.site-menubar > div > div.scrollable-container > div > ul > li:nth-child(6) > a");
}
