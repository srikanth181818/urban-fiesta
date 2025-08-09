package com.example.stringservicesdemo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;

@SpringBootTest
public class Stringservicedemotest {

   @Autowired
    private Stringservices stringservice;
    @Test
    void  displayFindLargestString(){
       ArrayList<String> arl = new ArrayList<>();
       arl.add("Srikanth");
       arl.add("Aria");
       arl.add("Jasmika");

       String result = stringservice.displayLargestString(arl);
       assertEquals("Srikanth",result,"Found the largest String");

    }
    @Test
    void displayFindLargestString1(){
        ArrayList<String> arl = new ArrayList<>();

        String result =stringservice.displayLargestString(arl);
        assertNull(result);

    }
}
