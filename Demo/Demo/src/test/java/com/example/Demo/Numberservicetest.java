package com.example.Demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class Numberservicetest {

    @Autowired
    private Numberservice numberservice;

    @Test
    void testDisplayNumberFound(){
            ArrayList<Integer> arl = new ArrayList<>();
            arl.add(1);
            arl.add(200);
            arl.add(10);
            arl.add(1000);

            boolean result = numberservice.display(arl);

            assertTrue(result, "The list should contain number 10");
    }
    @Test
    void testDisplayNumberNotFound(){
    ArrayList<Integer> arl = new ArrayList<Integer>();
    arl.add(1);
    arl.add(100);
    arl.add(1000);

    boolean result = numberservice.display(arl);

assertFalse(result,"list doesnt Number not found 10" ) ;
}
    }
