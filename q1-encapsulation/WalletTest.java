// Name: Issah Hasana
// Student ID: 22490209
// Question: 1 - Encapsulation
public class WalletTest {
public static void main(String[] args) {
MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
MoMoWallet wallet2 = new MoMoWallet("Kofi Asare", "0559876543", "5678");
System.out.println("Deposit tests:");
System.out.println("Wallet 1 deposit: " + wallet1.deposit(2000));
System.out.println("Wallet 1 invalid deposit: " + wallet1.deposit(-500));
System.out.println("Wallet 2 deposit: " + wallet2.deposit(1000));
System.out.println("\nWithdrawal tests:");
System.out.println("Wrong PIN: " + wallet1.withdraw(500, "9999"));
System.out.println("Correct PIN: " + wallet1.withdraw(500, "1234"));
System.out.println("Insufficient balance: " + wallet1.withdraw(5000, "1234"));
System.out.println("\nTransfer tests:");
System.out.println("Transfer to wallet 2: " + wallet1.transfer(wallet2, 300, "1234"));
System.out.println("Transfer to same wallet: " + wallet1.transfer(wallet1, 100, "1234"));
System.out.println("Wallet 1 balance: " + wallet1.getBalance());
System.out.println("Wallet 2 balance: " + wallet2.getBalance());
System.out.println("\nDaily limit test:");
wallet1.deposit(6000);
System.out.println("Withdrawal above daily limit: " + wallet1.withdraw(4500, "1234"));

System.out.println("\nPIN change tests:");
System.out.println("Change PIN: " + wallet1.changePin("1234", "4321"));
System.out.println("Old PIN should fail: " + wallet1.withdraw(100, "1234"));
System.out.println("Transfer to null wallet: " + wallet1.transfer(null, 100, "1234"));


System.out.println("New PIN should work: " + wallet1.withdraw(100, "4321"));

System.out.println("\nInvalid phone number test:");
try {
    new MoMoWallet("Invalid User", "12345", "1111");
} catch (IllegalArgumentException e) {
    System.out.println("Invalid phone caught: " + e.getMessage());
}

System.out.println("\nFinal wallet details:");
System.out.println(wallet1);
System.out.println(wallet2);
System.out.println("Wallet 1 transactions: " + wallet1.getTransactionCount());
System.out.println("Wallet 2 transactions: " + wallet2.getTransactionCount());
    }
}