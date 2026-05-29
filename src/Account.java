class Account {
    private final long accountNumber;
    private long balance;
    private final AccountType accountType;

    public Account(long accountNumber, AccountType accountType, long balance) {
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public long getBalance() {
        return balance;
    }

    public void deposit(long amount) {
        if (amount > 0) balance += amount;
    }

    public void withdraw(long amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
        } else {
            throw new IllegalArgumentException("Invalid withdrawal");
        }
    }
}