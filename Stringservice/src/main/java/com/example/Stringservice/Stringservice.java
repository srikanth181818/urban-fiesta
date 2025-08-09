package com.example.Stringservice;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;

@Service
public class Stringservice {
    public String displayFindLargestString(ArrayList arl){
        if(arl==null || arl.isEmpty()){
            return null;
        }
        System.out.print("Original list:" + arl);

        Iterator<String> it = arl.iterator();
        String largest = it.next();
        System.out.println("Start with: " + largest);
        while (it.hasNext()){
            String current = it.next();
            System.out.println("Checking: " + current);
            if (current.length()>largest.length()) {
                System.out.println("Updating largest → " + current);
                largest=current;

            }
        }
        System.out.println("Found Largest String:"+largest);
        return largest;
    }

    }
