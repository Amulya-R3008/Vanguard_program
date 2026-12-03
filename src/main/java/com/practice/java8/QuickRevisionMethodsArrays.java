package com.practice.java8;

public class QuickRevisionMethodsArrays {

    //=====varargs =======
    public int sum(int... numbers){     //must be last parameter
        int total=0;
        for(int i:numbers){
            total+=i;
        }

        return total;
    }

    //====pass by value====
    //java is always pass by value
    // for primitives -> copies the value
    // for objects -> copies the reference (not the object)

    public void modify(int x,int[] arr){
        x=100;
        arr[0]=100;
        System.out.println(arr[0]);
        System.out.println(x);
    }
    public static void main(String[] args) {
        QuickRevisionMethodsArrays quick = new QuickRevisionMethodsArrays();
        quick.sum(1,2,3);
        quick.modify(1,new int[]{1,2});
        /*
        x: A copy of the primitive value 1 is passed. Changing it to 100 doesn't affect the original variable.
        arr: A copy of the array reference is passed. Both references point to the same array object.
        So modifying arr[0] changes the original array.
         */

        //======TYPE CASTING=======
        //widening (implicit): int->long->float->double
        //narrowing (explicit): double->float->long->int (may lose data)
        double d= 10; //implicit widening
        int i=(int) 10.5; //explicit narrowing -> 10
        System.out.println(d+" "+i);

        //======wrapper classes & autoboxing =====
        Integer n=10;   //autoboxing (int -> Integer)
        int val = n;    //unboxing (Integer -> int)

        System.out.println(n+" "+val);

        //INTEGER CACHE INTERVIEW QUESTION
        Integer a=127;
        Integer b=127;
        System.out.println(a==b);  //true (cached range: -128 to 127)

        Integer c= 128;
        Integer d2=128;
        System.out.println(c==d2); //false (outside cached range)
        System.out.println(c.equals(d2)); //true


    }
}
