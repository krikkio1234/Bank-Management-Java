import java.util.HashMap;
import java.util.Scanner;

public class SistemaBancario {
    public static void main(String[] args) {
        
        HashMap<Integer, ContoCorrente> map = new HashMap<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("==========================");
        System.out.println("Welcome in banking system!");
        System.out.println("==========================");

        System.err.println(("Registration..."));

        System.out.print("Enter your name: ");
        String name = scanner.nextLine().toUpperCase();

        System.out.print("Enter your surname: ");
        String surname = scanner.nextLine();

        System.out.print("Enter your username in the bank: ");
        String username = scanner.nextLine();

        System.out.print("Enter your pin: ");
        String pin = scanner.nextLine();

        while (pin.length() != 5) {
            System.out.println("Pin must have five numbers");
            System.out.print("Enter your pin: ");
            pin = scanner.nextLine();
        }

        ContoCorrente contoCorrente;
        Integer key = Integer.valueOf(pin);
        map.put(key, contoCorrente = new ContoCorrente(name, surname, username, pin, 0));
        
        boolean exitTheProgramm = false;
        while (!exitTheProgramm) {
            System.out.println("\nChoose one of this options: ");
            System.out.println("1. Deposit money");
            System.out.println("2. Withdraws money");
            System.out.println("3. Wire transfer");
            System.out.println("4. Show balance");
            System.out.println("0. Exit the programm");
            System.out.print("Insert your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            System.out.println();

            switch (choice) {
                case 1 -> {
                    //deposit
                    if(contoCorrente.accessBanking()){
                        double money = contoCorrente.sumOfMoney();
                        money = contoCorrente.lowerOrEven(money);
                        contoCorrente.setBalance(contoCorrente.getBalance() + money);
                        System.out.println("Updated balance!");
                    }
                    else System.out.println("Pin is incorrect");
                }
                case 2 -> {
                    if(contoCorrente.accessBanking()){
                        if (contoCorrente.getBalance() > 0){
                            System.out.println("Your current balance is: " + contoCorrente.getBalance());
                            double money = contoCorrente.sumOfMoney();
                            money = contoCorrente.moneyHigherThanBalance(money);
                            contoCorrente.setBalance(contoCorrente.getBalance() - money);
                            System.out.println("Update balance!");
                        }
                        else System.out.println("Balance insufficent to withdraw!");
                    }
                    else System.out.println("Pin is incorrect");
                }
                case 3 -> {
                    contoCorrente.setBalance(contoCorrente.wireTransfer(contoCorrente.getBalance())); 
                }
                case 4 -> {
                    contoCorrente.showBalance(contoCorrente.getBalance());
                }
                case 0 -> {
                    exitTheProgramm = true;
                }
                default -> System.out.println("Error");
            }
        }
        System.out.println("Bye!");
        scanner.close();
    }
}
