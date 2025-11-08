package ru.netology.geo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.netology.entity.Country;
import ru.netology.entity.Location;

import static org.junit.jupiter.api.Assertions.*;

class GeoServiceImplTest {
    @Test
    @DisplayName("Принадлежит российскому сегменту, если IP начинается с 172")
    public void testIp_belongsToTheRussianSegment_whenDoesItStartAt172() {
        GeoServiceImpl geoService = new GeoServiceImpl();

        Location location = geoService.byIp("172.0.32.11");

        assertEquals(Country.RUSSIA, location.getCountry());
        assertEquals("Moscow", location.getCity());
    }
    @Test
    @DisplayName("Принадлежит американскому сегменту, если IP начинается с 96")
    public void testIp_belongstoAmericanSegment_whenDoesItStartAt96(){
        GeoServiceImpl geoService = new GeoServiceImpl();

        Location location = geoService.byIp("96.44.183.149");

        assertEquals(Country.USA, location.getCountry());
        assertEquals("New York", location.getCity());
    }


}