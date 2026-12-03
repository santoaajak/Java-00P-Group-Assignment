public class BankAccount {

    //Question 1 a:
    // A class in Java is a blueprint or template used to create objects.

    //Example a:
    //BankAccount class can define the account holder's name, account number and account balance.
    //An object is an instance of a class.
    //it is created from a class and contains actual values for properties defined in that class.

    //Example b:
    // A bank account belonging to James, with account number 12345 and,
    // a balance of 5,000 is an object created from class.

    //Question 1 b: (PRACTICALS)
    String accountNumber;
    String ownerName;
    double balance;

    public BankAccount(String accountNumber, String ownerName, double balance,
                       double withdrawal) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
        } else {
            System.out.println("Insufficient funds.");
        }
    }

       void printDetails(){
    System.out.printf("Account Number: %s\nOwner Name: %s\nBalance: %.2f\n",accountNumber,ownerName,balance);
}

    public static void main(String[] args) {

        BankAccount account = new BankAccount ("123456", "Adam", 50000, 0.0);

        account.printDetails();

        account.deposit(30000.0);

        account.withdraw(1000);

    }
}
