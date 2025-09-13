package com.automatizacion.locators.admin;

import org.openqa.selenium.By;

public class LocatorsModuloSector {
  public By tituloAdministrarSectores = By.cssSelector("#usuarios > div > div > div.panel-heading > h3");
  public By inputBuscarSector = By.cssSelector("#ContentPlaceHolder_GridSector_DXSE_I");
  public By btnNuevoSector = By.cssSelector("#ContentPlaceHolder_GridSector_DXCBtn0_CD");
  public By btnActualizarSector = By.cssSelector("#ContentPlaceHolder_GridSector_DXCBtn1_CD");
  public By inputNuevoSector = By.cssSelector("#ContentPlaceHolder_GridSector_DXEditor1_I");
  public By inputTemaSector = By.cssSelector("#ContentPlaceHolder_GridSector_DXEditor2_I");
}
