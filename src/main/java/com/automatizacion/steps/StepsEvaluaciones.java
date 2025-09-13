package com.automatizacion.steps;

import com.automatizacion.pages.page.evaluaciones_page.EvaluacionesPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepsEvaluaciones {
  EvaluacionesPage evaluacionesPage;

  String url = "https://bioseguridad.godoycordoba.com";
  String urlRegistro = "https://bioseguridad.godoycordoba.com/Registro.aspx";

  @Given("Abrir pagina GodoyCordoba")
  public void openPageGodoyCordoba(){
    Hooks.driver.get(url);
    evaluacionesPage = new EvaluacionesPage(Hooks.driver);
  }

  @When("El usuario ingresa un usuario inexistente")
  public void ingresarUsuarioInexistente(){
    evaluacionesPage.loginUsuario();
  }

  @Then("El usuario registra un nuevo usuario")
  public void registrarUsuarioNuevo() throws InterruptedException {
    evaluacionesPage.registrarNuevoUsuario();
  }

  @And("El usuario ingresa un usuario nuevo")
  public void ingresarUsuarioNuevo(){
    evaluacionesPage.loginUsuarioNuevo();
  }
}
