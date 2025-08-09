package com.example.Stringservice;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;

@SpringBootTest
public class Stringservicetest {

    @Autowired
    private Stringservice Stringservice;

    @Test
    void testDisplayLargestString() {
        ArrayList<String> arl = new ArrayList<>();
        arl.add("Srikanth");
        arl.add("Aria");
        arl.add("Jasmika");

        String result = Stringservice.displayFindLargestString(arl);
        assertEquals("Srikanth", result, "list contains the largest String");
        ;
    }

    @Test
    void testDisplayLargestString1() {
        ArrayList<String> arl = new ArrayList<>();
        arl.add("Aria");
        arl.add("Jasmika Aria");

        String result = Stringservice.displayFindLargestString(arl);
        assertEquals("Jasmika Aria", result, "list contains the largest String");
        ;
    }

    @Test
    void testDisplayLargestString2() {
        ArrayList<String> arl = new ArrayList<>();

        String result = Stringservice.displayFindLargestString(arl);
          assertNull( result, "list has no values");
        ;
    }
}