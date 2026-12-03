package com.practice.java8.Strings;

import java.util.Arrays;

public class StringDemo {
    public static void main(String[] args) {
        //===string pool===

        String s1= "Hello";   // Goes to String Pool
        String s2= "Hello";   // points to same obj in pool
        String s3=new String("Hello"); // creates new object in heap

        System.out.println(s1==s2);  //true same reference in pool
        System.out.println(s1==s3);  //false diff objects
        System.out.println(s1.equals(s3)); //true same content

        //==str builder===
        StringBuilder sb=new StringBuilder("Hello");
        System.out.println(sb.append(" world"));  // modifies same object, no new object created
        System.out.println(sb.insert(0,"start"));  // insert at position
        System.out.println(sb.delete(0,5)); // delete range
        System.out.println(sb.reverse());

        //==impo str methods===
        String  str="Hello World";
        System.out.println(str.charAt(0)+"\n"+
                str.substring(0,5)+"\n"+
                str.indexOf("World")+"\n"+
                str.contains("World")+"\n"+

                str.trim()+"\n"+
                str.toUpperCase()+"\n"+
                str.replace("World","java"));

        String s[]=str.split(" ");
        System.out.println(Arrays.toString(s));

        char a[]=str.toCharArray();
        System.out.println(Arrays.toString(a));


        // Java 11+ useful methods
        String blank = "    ";
        System.out.println(blank.isBlank());    // true (checks whitespace too, unlike isEmpty)
        System.out.println("Hello".repeat(2));
        System.out.println(" Hello ".strip()); // "Hello" (Unicode-aware trim)

    }
}
