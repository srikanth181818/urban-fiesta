package com.example.Demo;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
@Service
public class Numberservice {
    public Boolean display(ArrayList arl){

        System.out.print(arl);
        Collections.sort(arl);
        System.out.print(arl);
        Iterator it = arl.iterator();
        while(it.hasNext())
            if (it.next().equals(10)){
                System.out.print("Number found");
                return true;
            }

        return false;

    }

}
