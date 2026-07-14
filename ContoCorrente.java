import java.util.Scanner;

public class ContoCorrente {
    
    Scanner scanner = new Scanner(System.in);

    private String name;
    private String surname;
    private String username;
    private String pin;
    private double balance;
    
    public ContoCorrente(String name, String surname, String username, String pin, double balance){
        this.name = name;
        this.surname = surname;
        this.username = username;
        this.pin = pin;
        this.balance = balance;
    }
    //get
    public String getName(){
        return this.name;
    }
    public String getSurname(){
        return this.surname;
    }
    public String getUsername(){
        return this.username;
    }
    public String getPin(){
        return this.pin;
    }
    public double getBalance(){
        return this.balance;
    }
    //set
    public void setUsername(String username){
        this.username = username;
    }
    public void setPin(String pin){
        this.pin = pin;
    }
    public void setBalance(double balance){
        this.balance = balance;
    }

    public double sumOfMoney(){
        System.out.print("Insert a sum of money: ");
        double money = scanner.nextDouble();
        scanner.nextLine();
        return money;
    }

    public void showBalance(double balance){
        System.out.println("The balance is: " + getBalance());
    }
    
    public double lowerOrEven(double money){
        while (money <= 0) {
            System.out.println("Can't deposit money lower or even than 0");
            money = sumOfMoney();
        }
        return money;
    }

    public double moneyHigherThanBalance(double money){
        while (money > getBalance()) {
            System.out.print("You cannot withdraw more than what you have in your account or can't withdraw  money lower or even than 0\nRetry: ");
            money = scanner.nextDouble();
        }
        return money;
    }

    public boolean accessBanking(){
        System.out.print("Insert the pin of your bancking account: ");
        String pinAcces = scanner.nextLine();
        if(pinAcces.equals(getPin())) return true;
        else return false;
    }

    public double wireTransfer(double balance){
        if(balance == 0){
            System.out.println("You cannot make a bank transfer if your balance is zero!");
            return balance;
        } 
        else if (accessBanking()){
            System.out.print("Enter the recipient's name: ");
            String name = scanner.nextLine();
            System.out.print("Enter the recipient's surname: ");
            String surname = scanner.nextLine();
            System.out.print("Enter the amount of money you want to transfer: ");
            double amountOfMoney = scanner.nextDouble();
            amountOfMoney = lowerOrEven(amountOfMoney);
            System.out.println("Name: " + name);
            System.out.println("Surname: " + surname);
            System.out.println("Amount of money: " + amountOfMoney);
            double newBalance = balance - amountOfMoney;
            return newBalance;
        }
        else return balance;
    }
}   