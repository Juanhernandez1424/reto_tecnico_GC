package com.automatizacion.pages.page.admin_page;

import com.automatizacion.locators.admin.LocatorsHome;
import com.automatizacion.pages.BasePage;
import org.openqa.selenium.WebDriver;

public class HomeAdmin extends BasePage {
  public HomeAdmin(WebDriver driver) {
    super(driver);
  }

  LocatorsHome locatorsHome = new LocatorsHome();

  public void ingresarModuloSector(){
    waitElementVisible(locatorsHome.listaModulos, 10);
    if(visibleElement(locatorsHome.listaModulos)){
      click(locatorsHome.moduloSector);
    }
  }

  public void ingresarModuloTemas(){
    waitElementVisible(locatorsHome.listaModulos, 10);
    if(visibleElement(locatorsHome.listaModulos)){
      click(locatorsHome.moduloTemas);
    }
  }

  public void ingresarModuloSubtemas(){
    waitElementVisible(locatorsHome.listaModulos, 10);
    if(visibleElement(locatorsHome.listaModulos)){
      click(locatorsHome.moduloSubtemas);
    }
  }

  public void ingresarModuloPreguntas(){
    waitElementVisible(locatorsHome.listaModulos, 10);
    if(visibleElement(locatorsHome.listaModulos)){
      click(locatorsHome.moduloPreguntas);
    }
  }
}
