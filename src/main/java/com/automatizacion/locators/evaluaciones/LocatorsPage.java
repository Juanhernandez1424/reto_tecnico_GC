package com.automatizacion.locators.evaluaciones;

import org.openqa.selenium.By;

public class LocatorsPage {
  public By imgLogin = By.cssSelector("#sidebar > div > div.loginlogo > img");
  public By inputUsuario= By.cssSelector("#TxtUsuario_I");
  public By inputConstrasena = By.cssSelector("#TxtClave_I");
  public By btnIngresar = By.cssSelector("#BtnIngresar_CD");
  public By spanDatosIncorrectos = By.cssSelector("#lblRes");
  public By linkRegistrarteAqui = By.cssSelector("#sidebar > div > p > a");
  public By tituloPageRegistro = By.cssSelector("/html/body/div/div/div/div/div[2]/h2");
  public By inputRazonSocial = By.cssSelector("#TxtNombre_I");
  public By inputNit = By.cssSelector("#TxtNit_I");
  public By selectSector = By.cssSelector("#LstSector_I");
  public By inputTelefono = By.cssSelector("#TxtTelefono_I");
  public By inputCorreo = By.cssSelector("#TxtCorreo_I");
  public By inputConstraseñaRegistro = By.cssSelector("#TxtClave_I");
  public By btnRegistrar = By.cssSelector("#BtnRegistrar_CD");
  public By cardCuentaUsuario = By.cssSelector("#ContentPlaceHolder_UpdatePanel > div > div > div > div.col-lg-3 > div > div");
  public By cardSpanNit = By.cssSelector("#ContentPlaceHolder_lblNit");
  public By cardSpanSector = By.cssSelector("#ContentPlaceHolder_lblSector");
  public By cardSpanTelefono = By.cssSelector("#ContentPlaceHolder_lblTelefono");
  public By cardSpanCorreo = By.cssSelector("#ContentPlaceHolder_lblCorreo");
}
