package com.practice.java8.OOPs;


//abstraction achieved through absract class and interface
abstract class NotificationService{
    //abstract method = no body child must implement
    abstract void sendNotification(String to,String message);

    //concrete method = has body, child inherits as-is
    public void log(String message){
        System.out.println("[LOG] "+java.time.LocalDateTime.now()+" "+message);
    }

    //template method pattern - define algorithm skeleton
    public final void send(String to,String  message){
        validate(to);
        sendNotification(to,message);
        log("notification sent to:"+to);
    }

    private  void validate(String to){
        if(to==null||to.isBlank()){
            throw new IllegalArgumentException("to cannot be blank");
        }
    }
}
class EmailNotification extends NotificationService {
    @Override
    void sendNotification(String to, String message) {
        System.out.println("Email sent to " + to + ": " + message);
    }

}

class SMSNotification extends NotificationService {
    @Override
    void sendNotification(String to, String message) {
        System.out.println("SMS sent to " + to + ": " + message);
    }
}

//====interface=====
interface Payable{
    double calculatePay(); //abstract by default

    //java 8 : default method (has body)
    default String getPaymentMethod(){
        return "bank transfer";

    }

    //java 8: static method
    static String getCurrency(){
        return "INR";
    }

}

interface Taxable{
    double calculateTax();
}

//class implements multiple interface
class Contractor implements Payable,Taxable{
    private double hourlyRate;
    private int hoursWorked;

    public Contractor(double hourlyRate, int hoursWorked) {
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public double calculateTax() {
        return calculatePay()*0.10; //10% tax
    }
}
public class AbstractionExample {
    public static void main(String[] args) {
        Contractor c=new Contractor(1000,12);
        System.out.println(c.calculateTax());
        System.out.println(c.calculatePay());

        EmailNotification e=new EmailNotification();
        e.sendNotification("123","Hello World");
        e.send("va1"," World");

        SMSNotification s=new SMSNotification();
        s.sendNotification("123sms","Hello World1");
        s.send("va2"," World2");
    }
}
