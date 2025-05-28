package com.automatizacion.locators;

import org.openqa.selenium.By;

public class LocatorsPracticeForm {
  public By practiceFormWrapper = By.xpath("//*[@id=\"app\"]/div/div/div/div[2]/div[2]");
  public By inputFirstName = By.cssSelector("#firstName");
  public By inputLastName = By.cssSelector("#lastName");
  public By inputEmail = By.cssSelector("#userEmail");
  public By optionsGender = By.xpath("//*[@id=\"genterWrapper\"]//label");
  public By inputMobile = By.cssSelector("#userNumber");
  public By inputDateOfBirth = By.xpath("//*[@id=\"dateOfBirthInput\"]");
  public By classNameYear = By.className("react-datepicker__year-select");
  public By classNameMonth = By.className("react-datepicker__month-select");
  public By classNameDay = By.className("react-datepicker__day");
  public By inputSubject = By.xpath("//*[@id=\"subjectsInput\"]");
  public By deleteOptionSubject = By.cssSelector("#subjectsContainer > div > div.subjects-auto-complete__value-container.subjects-auto-complete__value-container--is-multi.subjects-auto-complete__value-container--has-value.css-1hwfws3 > div.css-1rhbuit-multiValue.subjects-auto-complete__multi-value > div.css-xb97g8.subjects-auto-complete__multi-value__remove");
  public By optionsHobbies = By.xpath("//*[@id=\"hobbiesWrapper\"]//label");
  public By checkBoxHobbiesMusic = By.xpath("//*[@id=\"hobbiesWrapper\"]/div[2]/div[3]/label");
  public By selectFilePicture = By.xpath("//*[@id=\"uploadPicture\"]");
  public By textAreaCurrentAddress = By.xpath("//*[@id=\"currentAddress\"]");
  public By inputSelectState = By.xpath("//*[@id=\"react-select-3-input\"]");
  public By inputSelectCity = By.xpath("//*[@id=\"react-select-4-input\"]");
  public By btnSubmit = By.xpath("//*[@id=\"submit\"]");

  // Localizadores de ventana modal de confirmación de envío de datos
  public By fieldStudentNameModal = By.xpath("//table[@class=\"table table-dark table-striped table-bordered table-hover\"]/tbody/tr/td[2]");
  public By fieldStudentEmailModal = By.xpath("//table[@class=\"table table-dark table-striped table-bordered table-hover\"]/tbody/tr[2]/td[2]");
  public By fieldStudentGenderModal = By.xpath("//table[@class=\"table table-dark table-striped table-bordered table-hover\"]/tbody/tr[3]/td[2]");
  public By fieldStudentMobileModal = By.xpath("//table[@class=\"table table-dark table-striped table-bordered table-hover\"]/tbody/tr[4]/td[2]");
  public By fieldStudentDateOfBirthModal = By.xpath("//table[@class=\"table table-dark table-striped table-bordered table-hover\"]/tbody/tr[5]/td[2]");
  public By fieldStudentSubjectsModal = By.xpath("//table[@class=\"table table-dark table-striped table-bordered table-hover\"]/tbody/tr[6]/td[2]");
  public By fieldStudentHobbiesModal = By.xpath("//table[@class=\"table table-dark table-striped table-bordered table-hover\"]/tbody/tr[7]/td[2]");
  public By fieldStudentPictureModal = By.xpath("//table[@class=\"table table-dark table-striped table-bordered table-hover\"]/tbody/tr[8]/td[2]");
  public By fieldStudentAddressModal = By.xpath("//table[@class=\"table table-dark table-striped table-bordered table-hover\"]/tbody/tr[9]/td[2]");
  public By fieldStudentStateAndCityModal = By.xpath("//table[@class=\"table table-dark table-striped table-bordered table-hover\"]/tbody/tr[10]/td[2]");
}
