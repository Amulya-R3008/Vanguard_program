package com.practice.java8.ExceptionDemo;

import javax.imageio.IIOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ExceptionDemo {
    public void readFile(){//old way
        BufferedReader br =null;
        try{
            br=new BufferedReader(new FileReader("C:\\Users\\AmulyaR\\Desktop\\Vanguard training\\java8\\src\\main\\java\\com\\practice\\java8\\ExceptionDemo\\file.txt"));
            String line = br.readLine();
            System.out.println(line);
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try{
                if(br!=null) br.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }

        //new way - autocloseable resources auto-closed
        try(BufferedReader br2=new BufferedReader(new FileReader("C:\\Users\\AmulyaR\\Desktop\\Vanguard training\\java8\\src\\main\\java\\com\\practice\\java8\\ExceptionDemo\\file.txt"))) {
            String line = br2.readLine();

        }catch (IOException e){
            e.printStackTrace();
        }
        // br2 is automatically closed here — even if exception occurs!
    }

    // ===== Custom Exception =====
    public class InsufficientBalanceException extends  Exception{
        private double amount;

        public  InsufficientBalanceException(String message,double amount){
            super( message);
            this.amount=amount;
        }

        public  double getAmount(){
            return  amount;
        }
    }

    // ===== Using Custom Exception =====
    public void withdraw(double amount,double balance) throws InsufficientBalanceException{
        if(amount>balance){
            throw new InsufficientBalanceException(
                    "can't withdraw "+ amount+".Balance: "+balance,amount
            );
        }
    }


    public static void main(String[] args) throws InsufficientBalanceException {
        ExceptionDemo exceptionDemo = new ExceptionDemo();
        exceptionDemo.readFile();
        exceptionDemo.withdraw(200,1);
    }
}

/*
// ===== Multi-catch (Java 7+) =====
    public void multiCatch() {
        try {
            // some code
        } catch (IOException | SQLException e) {  // ONE catch for multiple types
            e.printStackTrace();
        }
    }
 */