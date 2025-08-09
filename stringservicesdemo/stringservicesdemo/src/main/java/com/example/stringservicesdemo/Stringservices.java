package com.example.stringservicesdemo;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;

@Service
public class Stringservices {
    public String displayLargestString(ArrayList arl){

        if(arl==null ||arl.isEmpty()){
            return null;
    }
         System.out.println("orinal list:"+ arl);

        Iterator<String> it =arl.iterator();
        String largest = it.next();
        System.out.println("Started:"+largest);
        while(it.hasNext()){
            String current= it.next();
            System.out.println("Checking:"+current);
             if(current.length()>largest.length()){
                 largest= current;
                 System.out.println("Found the Largest String");
             }
        }
        System.out.println("the largest String is:"+largest);
        return largest;
    }

 }

