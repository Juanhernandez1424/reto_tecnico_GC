package com.automatizacion.pages.page.admin_page;

import com.automatizacion.locators.admin.LocatorsModuloTemas;
import com.automatizacion.pages.BasePage;
import com.automatizacion.pages.page.VariablesCompartidas;
import org.openqa.selenium.WebDriver;

public class TemasAdmin extends BasePage {
  String tituloModuloTemas = "Administrar temas";
  String nuevoTema = "Tema SQA JH";

  LocatorsModuloTemas locatorsModuloTemas = new LocatorsModuloTemas();
  VariablesCompartidas varsCompartidas;

  public TemasAdmin(WebDriver driver) {
    super(driver);
  }

  public TemasAdmin(WebDriver driver, VariablesCompartidas vs) {
    super(driver);
    varsCompartidas = vs;
  }

  public void crearTemas() throws InterruptedException {
    waitElementVisible(locatorsModuloTemas.tituloAdministrarTemas, 10);
    if(visibleElement(locatorsModuloTemas.tituloAdministrarTemas)
            && assertEquals(locatorsModuloTemas.tituloAdministrarTemas, tituloModuloTemas)){
      String sector = varsCompartidas.sectorCreado;
      for (int i = 0; i < 3; i++) {
        click(locatorsModuloTemas.btnNuevoTema);
        waitElementToBeClickable(locatorsModuloTemas.selectSector, 10);
        input(locatorsModuloTemas.selectSector, sector);
        enter(locatorsModuloTemas.selectSector);
        input(locatorsModuloTemas.inputNuevoTema, nuevoTema);
        input(locatorsModuloTemas.inputSubTema, "1");
        screenShot();
        click(locatorsModuloTemas.btnActualizarTema);
        Thread.sleep(3000);
        input(locatorsModuloTemas.inputBuscarTema, nuevoTema);
        Thread.sleep(3000);
        screenShot();
      }
      varsCompartidas.temaCreado = nuevoTema;
    }
  }
}
