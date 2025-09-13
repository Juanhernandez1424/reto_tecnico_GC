package com.automatizacion.locators.admin;

import org.openqa.selenium.By;

public class LocatorsModuloSubtemas {
  public By tituloAdministrarSubtemas = By.cssSelector("#usuarios > div > div > div.panel-heading > h3");
  public By inputBuscarSubtema = By.cssSelector("#ContentPlaceHolder_GridSubtema_DXSE_I");
  public By btnNuevoSubtema = By.cssSelector("#ContentPlaceHolder_GridSubtema_DXCBtn0_CD");
  public By btnActualizarSubtema = By.cssSelector("#ContentPlaceHolder_GridSubtema_DXCBtn1_CD");
  public By selectSector = By.cssSelector("#ContentPlaceHolder_GridSubtema_DXEditor1_I");
  public By selectTema = By.cssSelector("#ContentPlaceHolder_GridSubtema_DXEditor2_I");
  public By inputNuevoSubtema = By.cssSelector("#ContentPlaceHolder_GridSubtema_DXEditor3_I");
  public By inputPreguntas = By.cssSelector("#ContentPlaceHolder_GridSubtema_DXEditor4_I");
}
