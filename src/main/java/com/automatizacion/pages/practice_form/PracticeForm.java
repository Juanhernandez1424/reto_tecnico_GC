package com.automatizacion.pages.practice_form;

import com.automatizacion.locators.LocatorsPracticeForm;
import com.automatizacion.pages.BasePage;
import org.openqa.selenium.WebDriver;

import java.io.File;

public class PracticeForm extends BasePage {

  public PracticeForm(WebDriver driver) {
    super(driver);
  }

  // Instancia de los localizadores de la página
  LocatorsPracticeForm locatorsPracticeForm = new LocatorsPracticeForm();

  // Variables de uso en la clase
  String firtNameStudent = "Juan";
  String lastNameStudent = "Hernández";
  String genderMale = "Male";
  String genderFemale = "Female";
  String genderOther = "Other";
  String emailStudent = "juan@demoqa.com";
  String mobileStudent = "3213213211";
  String mobileLessStudent = "321";
  String mobileGreaterStudent = "321321321321321";
  String yearBirthStudent = "1999";
  String monthBirthStudent = "September";
  String dayBirthStudent = "19";
  String subjectEnglishStudent = "english";
  String subjectMathsStudent = "maths";
  String subjectArtsStudent = "arts";
  String hobbieSports = "Sports";
  String hobbieReading = "Reading";
  String hobbieMusic = "Music";
  File file = new File("src/test/resources/assets/seguros_bolivar_logo.png");
  String pictureStudent = file.getAbsolutePath();
  String currentAddressStudent = "Cl 1 1 1";
  String stateStudent = "Rajasthan";
  String cityStudent = "Jaipur";
  String colorRequiredField = "#dc3545";
  String colorAcceptField = "#28a745";
  String invalidEmail = "asd@asd";

  public void completeFormAllFields(){
    waitElementVisible(locatorsPracticeForm.practiceFormWrapper, 10);
    if(visibleElement(locatorsPracticeForm.practiceFormWrapper)){
      input(locatorsPracticeForm.inputFirstName, firtNameStudent);
      input(locatorsPracticeForm.inputLastName, lastNameStudent);
      input(locatorsPracticeForm.inputEmail, emailStudent);
      selectInputOptions(locatorsPracticeForm.optionsGender, genderMale);
      input(locatorsPracticeForm.inputMobile, mobileStudent);
      selectDatePicker(
              locatorsPracticeForm.inputDateOfBirth,
              locatorsPracticeForm.classNameYear,
              locatorsPracticeForm.classNameMonth,
              locatorsPracticeForm.classNameDay,
              yearBirthStudent,
              monthBirthStudent,
              dayBirthStudent);
      input(locatorsPracticeForm.inputSubject, subjectEnglishStudent);
      enter(locatorsPracticeForm.inputSubject);
      scrollDown(500);
      click(locatorsPracticeForm.checkBoxHobbiesMusic);
      input(locatorsPracticeForm.selectFilePicture, pictureStudent);
      input(locatorsPracticeForm.textAreaCurrentAddress, currentAddressStudent);
      input(locatorsPracticeForm.inputSelectState, stateStudent);
      enter(locatorsPracticeForm.inputSelectState);
      input(locatorsPracticeForm.inputSelectCity, cityStudent);
      enter(locatorsPracticeForm.inputSelectCity);
      screenShot();
      click(locatorsPracticeForm.btnSubmit);
    }
  }

  public void checkSentFields(){
    waitElementVisible(locatorsPracticeForm.fieldStudentNameModal, 10);
    assertEquals(locatorsPracticeForm.fieldStudentNameModal, firtNameStudent + " " + lastNameStudent);
    assertEquals(locatorsPracticeForm.fieldStudentEmailModal, emailStudent);
    assertEquals(locatorsPracticeForm.fieldStudentGenderModal, genderMale);
    assertEquals(locatorsPracticeForm.fieldStudentMobileModal, mobileStudent);
    assertEquals(locatorsPracticeForm.fieldStudentDateOfBirthModal, dayBirthStudent + " " + monthBirthStudent + "," + yearBirthStudent);
    assertEquals(locatorsPracticeForm.fieldStudentSubjectsModal, subjectEnglishStudent);
    assertEquals(locatorsPracticeForm.fieldStudentHobbiesModal, hobbieMusic);
    assertEquals(locatorsPracticeForm.fieldStudentAddressModal, currentAddressStudent);
    assertEquals(locatorsPracticeForm.fieldStudentStateAndCityModal, stateStudent + " " + cityStudent);
    screenShot();
  }

  public void sentFormNoRequiredFiels(){
    waitElementToBeClickable(locatorsPracticeForm.btnSubmit, 10);
    scrollDown(500);
    click(locatorsPracticeForm.btnSubmit);
    borderColorField(locatorsPracticeForm.inputFirstName, colorRequiredField);
    borderColorField(locatorsPracticeForm.inputLastName, colorRequiredField);
    borderColorField(locatorsPracticeForm.optionsGender, colorRequiredField);
    borderColorField(locatorsPracticeForm.inputMobile, colorRequiredField);
    screenShot();
  }

  public void completeRequiredFields(){
    input(locatorsPracticeForm.inputFirstName, firtNameStudent);
    input(locatorsPracticeForm.inputLastName, lastNameStudent);
    selectInputOptions(locatorsPracticeForm.optionsGender, genderFemale);
    input(locatorsPracticeForm.inputMobile, mobileStudent);
    screenShot();
    click(locatorsPracticeForm.btnSubmit);
  }

  public void checkSentRequiredFields(){
    waitElementVisible(locatorsPracticeForm.fieldStudentNameModal, 10);
    assertEquals(locatorsPracticeForm.fieldStudentNameModal, firtNameStudent + " " + lastNameStudent);
    assertEquals(locatorsPracticeForm.fieldStudentGenderModal, genderFemale);
    assertEquals(locatorsPracticeForm.fieldStudentMobileModal, mobileStudent);
    screenShot();
  }

  public void sendLimitLessField(){
    waitElementVisible(locatorsPracticeForm.inputMobile, 10);
    if(visibleElement(locatorsPracticeForm.inputMobile)){
      input(locatorsPracticeForm.inputMobile, mobileLessStudent);
      scrollDown(500);
      click(locatorsPracticeForm.btnSubmit);
      borderColorField(locatorsPracticeForm.inputMobile, colorRequiredField);
      screenShot();
    }
  }

  public void sendLimitGreaterField(){
    waitElementVisible(locatorsPracticeForm.inputMobile, 10);
    if(visibleElement(locatorsPracticeForm.inputMobile)){
      input(locatorsPracticeForm.inputMobile, mobileGreaterStudent);
      notEquals(locatorsPracticeForm.inputMobile, mobileGreaterStudent);
      screenShot();
    }
  }

  public void sendLimitField(){
    waitElementVisible(locatorsPracticeForm.inputMobile, 10);
    if(visibleElement(locatorsPracticeForm.inputMobile)){
      input(locatorsPracticeForm.inputMobile, mobileStudent);
      borderColorField(locatorsPracticeForm.inputMobile, colorAcceptField);
      screenShot();
    }
  }

  public void sendInvalidEmail(){
    waitElementVisible((locatorsPracticeForm.inputEmail), 10);
    if(visibleElement(locatorsPracticeForm.inputEmail)){
      input(locatorsPracticeForm.inputEmail, invalidEmail);
      scrollDown(500);
      click(locatorsPracticeForm.btnSubmit);
      screenShot();
      borderColorField(locatorsPracticeForm.inputEmail, colorRequiredField);
    }
  }

  public void sendValidEmail(){
    waitElementVisible(locatorsPracticeForm.inputEmail, 10);
    if(visibleElement(locatorsPracticeForm.inputEmail)){
      input(locatorsPracticeForm.inputEmail, emailStudent);
      borderColorField(locatorsPracticeForm.inputEmail, colorAcceptField);
      screenShot();
    }
  }

  public void selectTwoHobbiesOneGender(){
    waitElementVisible(locatorsPracticeForm.optionsGender, 10);
    if(visibleElement(locatorsPracticeForm.optionsGender)){
      selectInputOptions(locatorsPracticeForm.optionsGender, genderOther);
      scrollDown(200);
      selectInputOptions(locatorsPracticeForm.optionsHobbies, hobbieSports);
      selectInputOptions(locatorsPracticeForm.optionsHobbies, hobbieReading);
      screenShot();
    }
  }

  public void selectThreeHobbiesOneGender(){
    waitElementVisible(locatorsPracticeForm.optionsGender, 10);
    if(visibleElement(locatorsPracticeForm.optionsGender)){
      selectInputOptions(locatorsPracticeForm.optionsGender, genderFemale);
      selectInputOptions(locatorsPracticeForm.optionsHobbies, hobbieMusic);
      selectInputOptions(locatorsPracticeForm.optionsHobbies, hobbieSports);
      selectInputOptions(locatorsPracticeForm.optionsHobbies, hobbieReading);
      screenShot();
    }
  }

  public void tryChooseMoreThanOne(){
    waitElementVisible(locatorsPracticeForm.optionsGender, 10);
    if(visibleElement(locatorsPracticeForm.optionsGender)){
      selectInputOptions(locatorsPracticeForm.optionsGender, genderMale);
      screenShot();
      selectInputOptions(locatorsPracticeForm.optionsGender, genderFemale);
      screenShot();
      selectInputOptions(locatorsPracticeForm.optionsGender, genderOther);
      screenShot();
    }
  }

  public void multipleSelectionOptionsSubjects(){
    waitElementVisible(locatorsPracticeForm.inputSubject, 10);
    if(visibleElement(locatorsPracticeForm.inputSubject)){
      input(locatorsPracticeForm.inputSubject, subjectEnglishStudent);
      enter(locatorsPracticeForm.inputSubject);
      input(locatorsPracticeForm.inputSubject, subjectMathsStudent);
      enter(locatorsPracticeForm.inputSubject);
      input(locatorsPracticeForm.inputSubject, subjectArtsStudent);
      enter(locatorsPracticeForm.inputSubject);
      screenShot();
    }
  }

  public void deleteOptionsSubjects(){
    waitElementToBeClickable(locatorsPracticeForm.deleteOptionSubject,10);
    click(locatorsPracticeForm.deleteOptionSubject);
    screenShot();
  }
}
