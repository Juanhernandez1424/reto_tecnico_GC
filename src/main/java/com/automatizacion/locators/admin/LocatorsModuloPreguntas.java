package com.automatizacion.locators.admin;

import org.openqa.selenium.By;

public class LocatorsModuloPreguntas {
  public By tituloAdministrarPreguntas = By.cssSelector("#usuarios > div > div > div.panel-heading > h3");
  public By inputBuscarPreguntas = By.cssSelector("#ContentPlaceHolder_GridPregunta_DXSE_I");
  public By btnNuevaPregunta = By.cssSelector("#ContentPlaceHolder_GridPregunta_DXCBtn0_CD");
  public By btnActualizarPregunta = By.cssSelector("#ContentPlaceHolder_GridPregunta_DXCBtn1_CD");
  public By selectSector = By.cssSelector("#ContentPlaceHolder_GridPregunta_DXEditor1_I");
  public By selectTema = By.cssSelector("#ContentPlaceHolder_GridPregunta_DXEditor2_I");
  public By selectTemaPrimeraOpcion = By.cssSelector("#ContentPlaceHolder_GridPregunta_DXEditor2_DDD_L_LBI0T0");
  public By selectTemaSegundaOpcion = By.cssSelector("#ContentPlaceHolder_GridPregunta_DXEditor2_DDD_L_LBI1T0");
  public By inputNuevaPregunta = By.cssSelector("#ContentPlaceHolder_GridPregunta_DXEditor4_I");
  public By inputRecomendacion = By.cssSelector("#ContentPlaceHolder_GridPregunta_DXEditor5_I");
}
