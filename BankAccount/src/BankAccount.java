class BankAccount {
    private String accountNumber;
    private String ownerName;
    private double balance;

    BankAccount(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;

        if (balance < 0) {
            System.out.println("Invalid balance.");
            this.balance = 0;
        } else {
            this.balance = balance;
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setOwnerName(String ownerName) {
        if (ownerName != null && !ownerName.trim().isEmpty()) {
            this.ownerName = ownerName;
        } else {
            System.out.println("Invalid owner name.");
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit success: " + amount);
        } else {
            System.out.println("Invalid deposit amount. Please enter a positive value.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount. Please enter a positive value.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful: " + amount);
        }
    }   

    public void displayInfo() {
        String hiddenAccount = "****" + accountNumber.substring(accountNumber.length() - 4);
        System.out.println("Account Number: " + hiddenAccount);
        System.out.println("Account Holder: " + ownerName);
        System.out.println("Balance: " + balance);
        System.out.println("----------------------");
    }

    public void transfer(BankAccount other, double amount) {
        if (amount <= 0) {
            System.out.println("Invalid transfer amount. Please enter a positive value.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            other.balance += amount;

            System.out.println("Transfer " + amount + " to account " + other.accountNumber + " successful");
        }
    }


    /*
    Không viết setter cho account number:
    Vì số tài khoản là định danh duy nhất của tài khoản ngân hàng.
    Nếu thay đổi:
    - có thể gây sai dữ liệu
    - mất liên kết giao dịch
    - ảnh hưởng hệ thống ngân hàng
    */
}