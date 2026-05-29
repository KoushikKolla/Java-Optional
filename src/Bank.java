import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class Bank {
    //Instance Variables
    private final long bankId;
    private final String bankName;

    // Using Map for fast lookup java 21 feature
    private final Map<Long, Customer> customers = new ConcurrentHashMap<>();

    //Constructor
    public Bank(long bankId, String bankName) {
        this.bankId = bankId;
        this.bankName = bankName;
    }

    // Add Customer
    public void addCustomer(Customer customer) {
        customers.put(customer.getCustomerNumber(), customer);
    }

    // Remove Customer
    public void removeCustomer(long customerNumber) {
        customers.remove(customerNumber);
    }

    // Add account to a customer
    public void addAccountToCustomer(long customerNumber, Account account) {
        Optional.ofNullable(customers.get(customerNumber))
                .ifPresent(customer -> customer.addAccount(account));
    }

    // Remove account from customer
    public void removeAccountFromCustomer(long customerNumber, long accountNumber) {
        Optional.ofNullable(customers.get(customerNumber))
                .ifPresent(customer -> customer.removeAccount(accountNumber));
    }

    // Deposit money
    public void addAmount(long customerNumber, long accountNumber, long amount) {
        Optional.ofNullable(customers.get(customerNumber))
                .flatMap(c -> c.getAccount(accountNumber))
                .ifPresent(acc -> acc.deposit(amount));
    }

    // Withdraw money
    public void withDrawAmount(long customerNumber, long accountNumber, long amount) {
        Optional.ofNullable(customers.get(customerNumber))
                .flatMap(c -> c.getAccount(accountNumber))
                .ifPresent(acc -> acc.withdraw(amount));
    }
}