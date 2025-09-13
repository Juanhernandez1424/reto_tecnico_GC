package com.automatizacion.pages.page.admin_page;

import com.automatizacion.locators.admin.LocatorsPageAdmin;
import com.automatizacion.model.Credenciales;
import com.automatizacion.pages.BasePage;
import org.openqa.selenium.WebDriver;

public class LoginAdmin extends BasePage {

  LocatorsPageAdmin locatorsAdmin = new LocatorsPageAdmin();

  public LoginAdmin(WebDriver driver) {
    super(driver);
  }

  public void loginUsuarioAdministrador() throws InterruptedException {
    waitElementVisible(locatorsAdmin.inputusuario, 10);
    if(visibleElement(locatorsAdmin.inputusuario)){
      input(locatorsAdmin.inputusuario, Credenciales.USUARIO_ADMIN);
      input(locatorsAdmin.inputConstrasena, Credenciales.PASS_ADMIN);
      click(locatorsAdmin.btnIngresar);
      Thread.sleep(5000);
    }
  }
}
