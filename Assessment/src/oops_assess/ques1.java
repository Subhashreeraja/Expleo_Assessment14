package oops_assess;
import java.util.*;
/*
 * 
 */
class Customer{
    int id;
    String name;
    char gender;

    Customer(int id,String name,char gender){
        this.id=id;
        this.name=name;
        this.gender=gender;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public char getGender() {
        return gender;
    }

    @Override
    public String toString() {
        return name + "(" + id +")";
    }
}

class Account{

    private int id;
    private Customer customer;
    private double balance;

    public Account(int id,Customer customer,double balance){
        this.id=id;
        this.customer=customer;
        this.balance=balance;
    }

    public Account(int id,Customer customer){
        this.id=id;
        this.customer=customer;
        this.balance = 0.0;
    }

    public int getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return customer.toString() + " balance=$" + String.format("%.2f", balance);
    }

    public Account deposit(double amount) {
        balance += amount;
        System.out.println("Amount deposited successfully");
        return this;
    }

    public Account withdraw(double amount) {
        if(balance >= amount) {
            balance -= amount;
        } else {
            System.out.println("Amount withdrawn exceeds the current balance!");
        }
        return this;
    }
}

public class ques1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("ACCOUNT DETAILS");

        System.out.print("ACCOUNT ID: ");
        int accId = sc.nextInt();

        System.out.print("CUSTOMER_ID: ");
        int custId = sc.nextInt();
        sc.nextLine();

        System.out.print("CUSTOMER NAME: ");
        String name = sc.nextLine();

        System.out.print("CUSTOMER_GENDER: ");
        char gender = sc.next().charAt(0);
        
        System.out.print("ACCOUNT_BALANCE: ");
        double balance= sc.nextInt();
        

        Customer customer = new Customer(custId, name, gender);
        Account account = new Account(accId, customer);

        int option;

        do {

            System.out.println("PLEASE SELECT ONE OPTION FROM BELOW");
            System.out.println("1.WITHDRAW");
            System.out.println("2.DEPOSIT");
            System.out.println("3.CHECK BALANCE");
            System.out.println("4.EXIT");

            System.out.print("OPTION: ");
            option = sc.nextInt();

            switch (option) {

                case 1:
                    System.out.print("ENTER AMOUNT TO WITHDRAW: ");
                    double w = sc.nextDouble();
                    account.withdraw(w);
                    break;

                case 2:
                    System.out.print("ENTER AMOUNT TO DEPOSIT: ");
                    double d = sc.nextDouble();
                    account.deposit(d);
                    break;

                case 3:
                    System.out.println("CURRENT BALANCE: " + (int)account.getBalance());
                    break;

                case 4:
                    System.out.println("THANK YOU FOR BANKING WITH US!!");
                    break;

                default:
                    System.out.println("INVALID OPTION");
            }

        } while (option != 4);

        sc.close();
    }
}