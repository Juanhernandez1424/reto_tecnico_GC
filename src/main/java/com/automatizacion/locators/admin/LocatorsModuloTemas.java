package com.automatizacion.locators.admin;

import org.openqa.selenium.By;

public class LocatorsModuloTemas {
  public By tituloAdministrarTemas = By.cssSelector("#usuarios > div > div > div.panel-heading > h3");
  public By inputBuscarTema = By.cssSelector("#ContentPlaceHolder_GridTema_DXSE_I");
  public By btnNuevoTema = By.cssSelector("#ContentPlaceHolder_GridTema_DXCBtn0_CD");
  public By btnActualizarTema = By.cssSelector("#ContentPlaceHolder_GridTema_DXCBtn1_CD");
  public By selectSector = By.cssSelector("#ContentPlaceHolder_GridTema_DXEditor1_I");
  public By inputNuevoTema = By.cssSelector("#ContentPlaceHolder_GridTema_DXEditor2_I");
  public By inputSubTema = By.cssSelector("#ContentPlaceHolder_GridTema_DXEditor3_I");
}
