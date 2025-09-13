package com.automatizacion.pages.page.admin_page;

import com.automatizacion.locators.admin.LocatorsModuloPreguntas;
import com.automatizacion.pages.BasePage;
import com.automatizacion.pages.page.VariablesCompartidas;
import org.openqa.selenium.WebDriver;

public class PreguntasAdmin extends BasePage {

  String tituloModuloPreguntas = "Administrar preguntas";
  String nuevaPregunta = "¿Pregunta SQA JH?";
  String recomendacionPregunta = "Recomendación SQA JH";

  LocatorsModuloPreguntas locatorsModuloPreguntas = new LocatorsModuloPreguntas();
  VariablesCompartidas varsCompartidas;

  public PreguntasAdmin(WebDriver driver) {
    super(driver);
  }

  public PreguntasAdmin(WebDriver driver, VariablesCompartidas vs) {
    super(driver);
    varsCompartidas = vs;
  }

  public void crearPreguntas() throws InterruptedException {
    waitElementVisible(locatorsModuloPreguntas.tituloAdministrarPreguntas, 10);
    if(visibleElement(locatorsModuloPreguntas.tituloAdministrarPreguntas)
            && assertEquals(locatorsModuloPreguntas.tituloAdministrarPreguntas, tituloModuloPreguntas)){
      String sector = varsCompartidas.sectorCreado;
      for (int i = 0; i < 3; i++) {
        click(locatorsModuloPreguntas.btnNuevaPregunta);
        waitElementToBeClickable(locatorsModuloPreguntas.selectSector, 10);
        input(locatorsModuloPreguntas.selectSector, sector);
        enter(locatorsModuloPreguntas.selectSector);
        Thread.sleep(2000);
        click(locatorsModuloPreguntas.selectTema);
        Thread.sleep(1000);
        click(locatorsModuloPreguntas.selectTemaSegundaOpcion);
        Thread.sleep(1000);
        click(locatorsModuloPreguntas.selectTema);
        Thread.sleep(1000);
        click(locatorsModuloPreguntas.selectTemaPrimeraOpcion);
        Thread.sleep(1000);
        input(locatorsModuloPreguntas.inputNuevaPregunta, nuevaPregunta);
        input(locatorsModuloPreguntas.inputRecomendacion, recomendacionPregunta);
        screenShot();
        click(locatorsModuloPreguntas.btnActualizarPregunta);
        Thread.sleep(3000);
        input(locatorsModuloPreguntas.inputBuscarPreguntas, nuevaPregunta);
        Thread.sleep(3000);
        screenShot();
      }
    }
  }
}
