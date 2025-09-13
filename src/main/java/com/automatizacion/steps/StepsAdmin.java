package com.automatizacion.steps;

import com.automatizacion.pages.page.VariablesCompartidas;
import com.automatizacion.pages.page.admin_page.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepsAdmin {

  String urlAdmin = "https://bioseguridad.godoycordoba.com/Admin/";

  VariablesCompartidas varsCompartidas;

  LoginAdmin loginAdmin;
  HomeAdmin homeAdmin;
  SectoresAdmin sectoresAdmin;
  TemasAdmin temasAdmin;
  SubtemasAdmin subtemasAdmin;
  PreguntasAdmin preguntasAdmin;

  @Given("Abrir pagina GodoyCordoba Admin")
  public void openPageGodoyCordobaADMIN(){
    Hooks.driver.get(urlAdmin);
    loginAdmin = new LoginAdmin(Hooks.driver);
    homeAdmin = new HomeAdmin(Hooks.driver);
    varsCompartidas = new VariablesCompartidas().getInstancia();
    sectoresAdmin = new SectoresAdmin(Hooks.driver, varsCompartidas);
    temasAdmin = new TemasAdmin(Hooks.driver, varsCompartidas);
    subtemasAdmin = new SubtemasAdmin(Hooks.driver, varsCompartidas);
    preguntasAdmin = new PreguntasAdmin(Hooks.driver, varsCompartidas);
  }

  @When("El usuario ingresa el usuario administrador")
  public void ingresarUsuarioAdministrador() throws InterruptedException {
    loginAdmin.loginUsuarioAdministrador();
  }

  @And("El usuario ingresa el módulo de Sector")
  public void ingresarModuloSector(){
    homeAdmin.ingresarModuloSector();
  }

  @Then("El usuario crear 3 diferentes sectores")
  public void crearSectores() throws InterruptedException {
    sectoresAdmin.crearSectores();
  }

  @And("El usuario ingresa el módulo de Temas")
  public void ingresarModuloTemas(){
    homeAdmin.ingresarModuloTemas();
  }

  @Then("El usuario crear 3 diferentes temas")
  public void crearTemas() throws InterruptedException {
    temasAdmin.crearTemas();
  }

  @And("El usuario ingresa el módulo de Subtemas")
  public void ingresarModuloSubtemas(){
    homeAdmin.ingresarModuloSubtemas();
  }

  @Then("El usuario crear 3 diferentes subtemas")
  public void crearSubtemas() throws InterruptedException {
    subtemasAdmin.crearSubtemas();
  }

  @And("El usuario ingresa el módulo de Preguntas")
  public void ingresarModuloPreguntas(){
    homeAdmin.ingresarModuloPreguntas();
  }

  @Then("El usuario crear 3 diferentes preguntas")
  public void crearPreguntas() throws InterruptedException {
    preguntasAdmin.crearPreguntas();
  }
}
