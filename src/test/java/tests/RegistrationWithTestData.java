package tests;

import org.junit.jupiter.api.Test;
import pages.RegistrationPage;
import pages.components.ModalComponent;


import static data.TestData.*;

public class RegistrationWithTestData extends TestBase {

RegistrationPage registrationPage = new RegistrationPage();
ModalComponent modalComponent= new ModalComponent();

    @Test
    void fillFormTest() {

        registrationPage.openPage()
                .setFirstName(firstName)
                .setLastName(lastName)
                .setEmail(email)
                .setGender(gender)
                .setPhoneNumber(phoneNumber)
                .setDateOfBirth(day, month, year)
                .setSubject(subject)
                .setHobby(hobby)
                .setPicture(avatar)
                .setAddress(streetAddress)
                .setState(state)
                .setCity(city)
                .submitForm();
        modalComponent.checkModalIsOpen()
                .checkResult("Student Name", firstName + " " + lastName)
                .checkResult("Student Email", email)
                .checkResult("Gender", gender)
                .checkResult("Mobile", phoneNumber)
                .checkResult("Date of Birth", day + " " + month + "," + year)
                .checkResult("Subjects", subject)
                .checkResult("Hobbies", hobby)
                .checkResult("Picture", avatar)
                .checkResult("Address", streetAddress)
                .checkResult("State and City", state + " " + city)
                .closeModal();
    }

    @Test
    void fillMinimalFormTest() {
        registrationPage.openPage()
                .setFirstName(firstName)
                .setLastName(lastName)
                .setGender(gender)
                .setPhoneNumber(phoneNumber)
                .submitForm();
        modalComponent.checkModalIsOpen()
                .checkResult("Student Name", firstName + " " + lastName)
                .checkResult("Gender", gender)
                .checkResult("Mobile", phoneNumber)
                .closeModal();
    }

    @Test
    void fillNegativeFormTest() {
        registrationPage.openPage()
                .submitForm()
                .checkValidation();
        modalComponent.checkModalIsNotOpen();
    }














}


