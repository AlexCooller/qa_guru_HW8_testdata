package tests;

import data.TestData;
import org.junit.jupiter.api.Test;
import pages.RegistrationPage;
import pages.components.ModalComponent;


import static data.TestData.*;

public class RegistrationWithTestData extends TestBase {

    RegistrationPage registrationPage = new RegistrationPage();
    ModalComponent modalComponent = new ModalComponent();
    TestData testData = new TestData();

    @Test
    void fillFormTest() {

        registrationPage.openPage()
                .delAds()
                .setFirstName(testData.firstName)
                .setLastName(testData.lastName)
                .setEmail(testData.email)
                .setGender(testData.gender)
                .setPhoneNumber(testData.phoneNumber)
                .setDateOfBirth(testData.day, testData.month, testData.year)
                .setSubject(testData.subject)
                .setHobby(testData.hobby)
                .setPicture(testData.avatar)
                .setAddress(testData.streetAddress)
                .setState(testData.state)
                .setCity(testData.city)
                .submitForm();
        modalComponent.checkModalIsOpen()
                .checkResult("Student Name", testData.firstName + " " + testData.lastName)
                .checkResult("Student Email", testData.email)
                .checkResult("Gender", testData.gender)
                .checkResult("Mobile", testData.phoneNumber)
                .checkResult("Date of Birth", testData.day + " " + testData.month + "," + testData.year)
                .checkResult("Subjects", testData.subject)
                .checkResult("Hobbies", testData.hobby)
                .checkResult("Picture", testData.avatar)
                .checkResult("Address", testData.streetAddress)
                .checkResult("State and City", testData.state + " " + testData.city)
                .closeModal();
    }

    @Test
    void fillMinimalFormTest() {
        registrationPage.openPage()
                .setFirstName(testData.firstName)
                .setLastName(testData.lastName)
                .setGender(testData.gender)
                .setPhoneNumber(testData.phoneNumber)
                .submitForm();
        modalComponent.checkModalIsOpen()
                .checkResult("Student Name", testData.firstName + " " + testData.lastName)
                .checkResult("Gender", testData.gender)
                .checkResult("Mobile", testData.phoneNumber)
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


