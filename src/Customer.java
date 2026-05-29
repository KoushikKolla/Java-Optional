import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

class Customer {
    private final long customerNumber;
    private String customerName;
    private final List<Account> accounts = new ArrayList<>();

    public Customer(long customerNumber, String customerName) {
        this.customerNumber = customerNumber;
        this.customerName = customerName;
    }

    public long getCustomerNumber() {
        return customerNumber;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public void removeAccount(long accountNumber) {
        accounts.removeIf(acc -> acc.getAccountNumber() == accountNumber);
    }

    public Optional<Account> getAccount(long accountNumber) {
        return accounts.stream()
                .filter(acc -> acc.getAccountNumber() == accountNumber)
                .findFirst();
    }
}