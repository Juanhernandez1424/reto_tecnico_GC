package com.automatizacion.pages.page.admin_page;

import com.automatizacion.locators.admin.LocatorsModuloSubtemas;
import com.automatizacion.pages.BasePage;
import com.automatizacion.pages.page.VariablesCompartidas;
import org.openqa.selenium.WebDriver;

public class SubtemasAdmin extends BasePage {

  String tituloModuloSubtemas = "Administrar subtemas";
  String nuevoSubtema = "Subtema SQA JH";

  LocatorsModuloSubtemas locatorsModuloSubtemas = new LocatorsModuloSubtemas();
  VariablesCompartidas varsCompartidas;

  public SubtemasAdmin(WebDriver driver) {
    super(driver);
  }

  public SubtemasAdmin(WebDriver driver, VariablesCompartidas vs) {
    super(driver);
    varsCompartidas = vs;
  }

  public void crearSubtemas() throws InterruptedException {
    waitElementVisible(locatorsModuloSubtemas.tituloAdministrarSubtemas, 10);
    if(visibleElement(locatorsModuloSubtemas.tituloAdministrarSubtemas)
            && assertEquals(locatorsModuloSubtemas.tituloAdministrarSubtemas, tituloModuloSubtemas)){
      String sector = varsCompartidas.sectorCreado;
      for (int i = 0; i < 3; i++) {
        click(locatorsModuloSubtemas.btnNuevoSubtema);
        waitElementToBeClickable(locatorsModuloSubtemas.selectSector, 10);
        input(locatorsModuloSubtemas.selectSector, sector);
        enter(locatorsModuloSubtemas.selectSector);
        Thread.sleep(2000);
        input(locatorsModuloSubtemas.inputNuevoSubtema, nuevoSubtema);
        input(locatorsModuloSubtemas.inputPreguntas, "1");
        screenShot();
        click(locatorsModuloSubtemas.btnActualizarSubtema);
        Thread.sleep(3000);
        input(locatorsModuloSubtemas.inputBuscarSubtema, nuevoSubtema);
        Thread.sleep(3000);
        screenShot();
      }
      varsCompartidas.subtemaCreado = nuevoSubtema;
    }
  }
}
