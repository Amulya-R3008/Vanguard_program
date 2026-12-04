package com.practice.java8.OOPs;


//=====compile time - method overloading =====
class Calculator{
    public  int add(int a,int b){
        return a+b;
    }
    public double add(double a,double b){
        return a+b;
    }
    public int add(int a,int b,int c){
        return  a+b+c;
    }
}

//=====Runtime: method overriding=======
class PaymentProcessor{
    //using our bankAccount from inheritance
    public static void processPayment(BankAccount account,double amount){
        //runtime polymorphism JVM decides which withdraw() to call
        //based on the actual object type not the reference type
        account.withdraw(amount);
    }

    public static void main(String[] args) {
        BankAccount savings = new SavingsAccount("123",200,10);
        processPayment(savings,100);  //min balance rules kicks here

        BankAccount current = new CurrentAccount("123",200,10);
        processPayment(current,100);  // withdraw with overdraft

        //same processpayment method calls diff behaviour

        // This is the POWER of polymorphism:
        // processPayment() doesn't know or care about the specific type
        // It just calls withdraw() and the correct version runs!
    }
}
public class PolymorphismExample {
    public static void main(String[] args) {
        Calculator c=new Calculator();
        System.out.println(c.add(1,2)+"\n"+
        c.add(1,2,3)+"\n"+
        c.add(1.1,2));



    }
}
