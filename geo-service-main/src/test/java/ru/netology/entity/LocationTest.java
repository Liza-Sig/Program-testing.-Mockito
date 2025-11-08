package ru.netology.entity;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.netology.i18n.LocalizationServiceImpl;

import static org.junit.jupiter.api.Assertions.*;

class LocationTest {
    @Test
    @DisplayName("Tест локализации отправляет русский текст когда страна Россия")
    public void testLocale_sendsRussianText_whenTheCountryIsRussia(){
        LocalizationServiceImpl localizationService = new LocalizationServiceImpl();

        String result = localizationService.locale(Country.RUSSIA);

        assertEquals("Добро пожаловать", result);
    }
    @Test
    @DisplayName("Tест локализации отправляет американский текст когда страна Нью-Йорк")
    public void testLocale_sendsAmericanText_whenTheCountryIsUSA(){
        LocalizationServiceImpl localizationService = new LocalizationServiceImpl();

        String result = localizationService.locale(Country.USA);

        assertEquals("Welcome", result);
    }

}