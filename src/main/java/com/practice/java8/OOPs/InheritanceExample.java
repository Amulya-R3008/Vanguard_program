package com.practice.java8.OOPs;

class BankAccount{
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount){
        if(amount>0){
            balance+=amount;
            System.out.println("deposited "+amount);
        }
    }

    public  void withdraw(double amount){
        if(amount>0 && amount<=balance){
            balance-=amount;
            System.out.println("withdraw: "+amount);
        }else{
            System.out.println("insufficient balance");
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }
}

class SavingsAccount extends  BankAccount{
    private double interestRate;

    public SavingsAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    public void applyInterest(){
        double interest = getBalance()*interestRate/100;
        deposit(interest);
        System.out.println("deposited applyinterest: "+interest);
    }

    //overriding parent method Runtime polymorphism
    public  void withdraw(double amount){
        if(getBalance()-amount<1000){ //min balance required
            System.out.println("min bal 1000 required");
        }else{
            super.withdraw(amount); //reuse parent logic
        }
    }
}

class CurrentAccount extends  BankAccount{
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public  void withdraw(double amount){
        if(amount>0 && amount<=getBalance() + overdraftLimit){
            setBalance(getBalance() - amount);
            System.out.println("withdraw: "+amount+" overdraft available");
        }else {
            System.out.println("exceeds overdraft limit");
        }
    }
}

public class InheritanceExample {
    public static void main(String[] args) {
//        BankAccount b = new BankAccount("123", 20000);
//        b.deposit(100);
//        System.out.println(b.getAccountNumber());
//         BankAccount b = new SavingsAccount("123",200,10);  //here we can access only parent class overrided methods in child not other methods of child
//         b.withdraw(10);
         SavingsAccount s=new SavingsAccount("123",200,10);
         s.applyInterest();
         BankAccount b= new CurrentAccount("12",222,1);
         b.withdraw(1);
    }
}
