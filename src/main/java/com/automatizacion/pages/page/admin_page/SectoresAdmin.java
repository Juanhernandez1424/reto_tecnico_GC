package com.automatizacion.pages.page.admin_page;

import com.automatizacion.locators.admin.LocatorsModuloSector;
import com.automatizacion.pages.BasePage;
import com.automatizacion.pages.page.VariablesCompartidas;
import org.openqa.selenium.WebDriver;

public class SectoresAdmin extends BasePage {
  String tituloModuloSectores = "Administrar sectores";
  String nuevoSector = "Sector SQA JH";

  LocatorsModuloSector locatorsModuloSector = new LocatorsModuloSector();
  VariablesCompartidas varsCompartidas;

  public SectoresAdmin(WebDriver driver) {
    super(driver);
  }

  public SectoresAdmin(WebDriver driver, VariablesCompartidas vs){
    super(driver);
    this.varsCompartidas = vs;
  }

  public void crearSectores() throws InterruptedException {
    waitElementVisible(locatorsModuloSector.tituloAdministrarSectores, 10);
    if(visibleElement(locatorsModuloSector.tituloAdministrarSectores)
            && assertEquals(locatorsModuloSector.tituloAdministrarSectores, tituloModuloSectores)){
      for (int i = 0; i < 3; i++) {
        click(locatorsModuloSector.btnNuevoSector);
        waitElementToBeClickable(locatorsModuloSector.inputNuevoSector, 10);
        input(locatorsModuloSector.inputNuevoSector, nuevoSector);
        input(locatorsModuloSector.inputTemaSector, "1");
        screenShot();
        click(locatorsModuloSector.btnActualizarSector);
        Thread.sleep(3000);
        input(locatorsModuloSector.inputBuscarSector, nuevoSector);
        Thread.sleep(3000);
        screenShot();
      }
      varsCompartidas.sectorCreado = nuevoSector;
    }
  }
}
