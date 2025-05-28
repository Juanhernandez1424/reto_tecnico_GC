package com.automatizacion.steps;

import com.automatizacion.pages.BasePage;
import com.automatizacion.pages.practice_form.PracticeForm;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

public class StepsPracticeForm{
  // Instancia del Page
  PracticeForm practiceForm;

  // Variables de uso en la clase
  String url = "https://demoqa.com/automation-practice-form";

  @Given("Abrir pagina demo qa")
  public void openPageDemoQA(){
    Hooks.driver.get(url);
    practiceForm = new PracticeForm(Hooks.driver);
  }

  /*----------------------------Realizar envío del formulario con todos los campos-------------------------------------*/
  @When("Completar todos los campos del formulario")
  public void completeAllFieldsForm(){
    practiceForm.completeFormAllFields();
  }

  @Then("Verificar informacion de envio del formulario")
  public void checkSentFields(){
    practiceForm.checkSentFields();
  }

  /*----------------------------Realizar envío de formulario sin campos obligatorios-----------------------------------*/
  @Then("Enviar formulario y verificar que no permita enviar")
  public void sentFormNoRequiredFiels(){
    practiceForm.sentFormNoRequiredFiels();
  }

  @And("Completar campos obligatorios")
  public void completeRequiredFields(){
    practiceForm.completeRequiredFields();
  }

  @Then("Validar envio de formulario con campo obligatorios")
  public void checkSentRequiredFields(){
    practiceForm.checkSentRequiredFields();
  }

  /*--------------------------------------Validar límite del campo mobile----------------------------------------------*/
  @When("Enviar cantidad de caracteres menor al limite del campo")
  public void sendLimitLessField(){
    practiceForm.sendLimitLessField();
  }

  @Then("Enviar cantidad de caracteres mayores al limite del campo")
  public void sendLimitGreaterField(){
    practiceForm.sendLimitGreaterField();
  }

  @And("Enviar cantidad exacta de caracteres del limite del campo")
  public void sendLimitField(){
    practiceForm.sendLimitField();
  }

  /*---------------------------------Validar correo incorrecto en el campo de email------------------------------------*/
  @When("Enviar correo incorrecto")
  public void sendInvalidEmail(){
    practiceForm.sendInvalidEmail();
  }

  @Then("Enviar correo correcto")
  public void sendValidEmail(){
    practiceForm.sendValidEmail();
  }

  /*----------------------------------------Combinar opciones de selección---------------------------------------------*/
  @When("Seleccionar dos hobbies con un genero")
  public void selectTwoHobbiesOneGender(){
    practiceForm.selectTwoHobbiesOneGender();
  }

  @Then("Seleccionar tres hobbies con un genero")
  public void selectThreeHobbiesOneGender(){
   practiceForm.selectThreeHobbiesOneGender();
  }

  @And("Intentar hacer selección de dos generos")
  public void tryChooseMoreThanOne(){
    practiceForm.tryChooseMoreThanOne();
  }

  /*-----------------------------------Realizar selección de múltiples subjects----------------------------------------*/
  @When("Seleccionar varias opciones en campo subjects")
  public void multipleSelectionOptionsSubjects(){
    practiceForm.multipleSelectionOptionsSubjects();
  }

  @Then("Eliminar algunas opciones del campo Subjects")
  public void deleteOptionsSubjects(){
    practiceForm.deleteOptionsSubjects();
  }
}
