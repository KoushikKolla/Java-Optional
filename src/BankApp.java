import java.util.Scanner;

//public class Main {
//    public static void main(String[] args) {
//            try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
//                for (int i = 0; i < 100; i++) {
//                    executor.submit(() -> {
//                        try {
//                            Thread.sleep(10);
//                            System.out.println("Done");
//                        } catch (InterruptedException e) {
//                            Thread.currentThread().interrupt();
//                        }
//                    });
//                }
//            }

public class BankApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // STEP 1: First ask account creation
        System.out.print("Do you want to create a bank account? (yes/no): ");
        String choice = sc.nextLine();

        if (!choice.equalsIgnoreCase("yes")) {
            System.out.println("Thank you!");
            return;
        }

        // STEP 2: Now ask bank selection
        Bank bank1 = new Bank(1L, "SBI");
        Bank bank2 = new Bank(2L, "HDFC");

        System.out.println("Choose Bank:");
        System.out.println("1. SBI");
        System.out.println("2. HDFC");

        int bankChoice = sc.nextInt();

        Bank bank = switch (bankChoice) {
            case 1 -> bank1;
            case 2 -> bank2;
            default -> throw new IllegalArgumentException("Invalid bank choice");
        };

        sc.nextLine();

        // STEP 3: Customer details
        System.out.print("Enter Customer ID: ");
        long customerId = sc.nextLong();
        sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        Customer customer = new Customer(customerId, name);
        bank.addCustomer(customer);

        // STEP 4: Account details
        System.out.print("Enter Account Number: ");
        long accNo = sc.nextLong();

        System.out.print("Enter Initial Balance: ");
        long balance = sc.nextLong();

        System.out.println("Choose Account Type: 1.SAVINGS 2.SALARY 3.CURRENT");
        int type = sc.nextInt();

        AccountType accountType = switch (type) {
            case 1 -> AccountType.SAVINGS;
            case 2 -> AccountType.SALARY;
            case 3 -> AccountType.CURRENT;
            default -> throw new IllegalArgumentException("Invalid type");
        };

        Account account = new Account(accNo, accountType, balance);
        bank.addAccountToCustomer(customerId, account);

        System.out.println("\nAccount created successfully in " + bankChoice + "\n");

        // STEP 5: Services menu
        while (true) {

            System.out.println("\nChoose Service:");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Exit");

            int service = sc.nextInt();

            switch (service) {

                case 1 -> {
                    long bal = customer.getAccount(accNo)
                            .map(Account::getBalance)
                            .orElse(0L);
                    System.out.println("Balance: " + bal);
                }

                case 2 -> {
                    System.out.print("Enter withdraw amount: ");
                    long w = sc.nextLong();
                    bank.withDrawAmount(customerId, accNo, w);
                    System.out.println("Withdraw successful");
                }

                case 3 -> {
                    System.out.print("Enter deposit amount: ");
                    long d = sc.nextLong();
                    bank.addAmount(customerId, accNo, d);
                    System.out.println("Deposit successful");
                }

                case 4 -> {
                    System.out.println("Thank you!");
                    sc.close();
                    return;
                }

                default -> System.out.println("Invalid option");
            }
        }
    }
}