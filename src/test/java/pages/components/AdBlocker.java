package pages.components;

import static com.codeborne.selenide.Selenide.executeJavaScript;

public class AdBlocker {

    public static void removeBanners() {
        executeJavaScript("$('footer').remove();");
        executeJavaScript("$('#fixedban').remove();");
    }
}
