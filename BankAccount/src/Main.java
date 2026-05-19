
public class Main {
   public static void main(String[] args) {
        BankAccount account1 = new BankAccount("123456789", "Nguyen Van A", 1000);

        BankAccount account2 = new BankAccount("987654321", "Tran Van B", 500);

        account1.displayInfo();
        account2.displayInfo();

        account1.deposit(200);

        // Nạp tiền lỗi
        account1.deposit(-50);

        // Rút tiền hợp lệ
        account1.withdraw(300);

        // Rút quá số dư
        account1.withdraw(5000);

        // Rút số âm
        account1.withdraw(-10);

        // Đổi tên hợp lệ
        account1.setOwnerName("Le Van C");

        // Đổi tên lỗi
        account1.setOwnerName("   ");

        // Chuyển tiền
        account1.transfer(account2, 200);

        // Chuyển tiền lỗi
        account1.transfer(account2, 10000);

        // Hiển thị sau giao dịch
        account1.displayInfo();
        account2.displayInfo();
    }
}