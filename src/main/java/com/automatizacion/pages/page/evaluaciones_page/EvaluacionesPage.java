package com.automatizacion.pages.page.evaluaciones_page;

import com.automatizacion.locators.evaluaciones.LocatorsPage;
import com.automatizacion.pages.BasePage;
import com.github.javafaker.Faker;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;

import java.util.Random;

public class EvaluacionesPage extends BasePage {

  public EvaluacionesPage(WebDriver driver) {
    super(driver);
  }

  LocatorsPage locators = new LocatorsPage();
  Faker faker = new Faker();
  Random random = new Random();

  // Variables para inicio de sesión.
  String usuarioLogin = faker.internet().emailAddress();
  String usuarioRegistro = usuarioLogin;
  String passwordLogin = faker.internet().password();
  String passwordRegistro = passwordLogin;
  String datosIncorrectos = "Datos incorrectos, porfavor intentelo nuevamente";

  String razonSocial = faker.company().name();
  Integer nitCompania = 100000000 + random.nextInt(999999999);
  Integer nitValidar = nitCompania;
  String sectorCompania = "Caficultor";
  String telefonocompania = faker.phoneNumber().phoneNumber();
  String telefonoValidar = telefonocompania;

  public void loginUsuario(){
    waitElementVisible(locators.imgLogin, 10);
    if(visibleElement(locators.imgLogin)){
      input(locators.inputUsuario, usuarioLogin);
      input(locators.inputConstrasena, passwordLogin);
      click(locators.btnIngresar);
    }
  }

  public void loginUsuarioNuevo(){
    waitElementVisible(locators.imgLogin, 10);
    if(visibleElement(locators.imgLogin)){
      input(locators.inputUsuario, usuarioRegistro);
      input(locators.inputConstrasena, passwordRegistro);
      click(locators.btnIngresar);
      waitElementVisible(locators.cardCuentaUsuario, 10);
    }

    if(assertEquals(locators.cardSpanNit, String.valueOf(nitValidar))&&
    assertEquals(locators.cardSpanSector, sectorCompania) &&
    assertEquals(locators.cardSpanTelefono, telefonoValidar)&&
    assertEquals(locators.cardSpanCorreo, usuarioRegistro)){
      screenShot();
      System.out.println("Usuario creado y logueado exitosamente");
    } else{
      System.out.println("El usuario no coincide con el creado");
    }
  }

  public void registrarNuevoUsuario() throws InterruptedException {
    waitElementVisible(locators.spanDatosIncorrectos, 10);
    if(visibleElement(locators.spanDatosIncorrectos)){
      screenShot();
      assertEquals(locators.spanDatosIncorrectos, datosIncorrectos);

      click(locators.linkRegistrarteAqui);

      /*
       *  Este bloque de código se incluye para no cargar animaciones ni esperas en la página.
       *  Debido a que al momento de ejecutar las pruebasm cuando redirecciona a registrar,
       *  se queda cargando la página y no finaliza la automatización
       */
      ((JavascriptExecutor) driver).executeScript(
              "document.querySelectorAll('.animsition').forEach(e => e.classList.remove('animsition'));"
      );

      try {
        waitElementToBeClickable(locators.inputRazonSocial, 10);
      } catch (TimeoutException e) {
        // Este bloque de código se agrega por si el navegador queda pegado cuando carga para redireccionar al page de registro
        driver.navigate().refresh();
        waitElementVisible(locators.inputRazonSocial, 15);
      }

      if (visibleElement(locators.inputRazonSocial)) {
        input(locators.inputRazonSocial, razonSocial);
        input(locators.inputNit, String.valueOf(nitCompania));
        input(locators.selectSector, sectorCompania);
        enter(locators.selectSector);
        input(locators.inputTelefono, telefonocompania);
        input(locators.inputCorreo, usuarioRegistro);
        input(locators.inputConstrasena, passwordLogin);
        screenShot();
        Thread.sleep(1000);
        click(locators.btnRegistrar);
      } else {
        System.out.println("Error al ingresar a Registro de Compañía");
      }
    }
  }
}
