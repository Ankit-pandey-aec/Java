public class BankAccount {
    private String accountHolderName;
    private String accountNumber;
    private Double accountBalance;

    public BankAccount(String accountHolderName, String accountNumber) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;

    }
    public BankAccount(String accountHolderName, String accountNumber,int money) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.accountBalance = (double)money;

    }
    public void depositMoney(int money){
        if (money >= 50000){
            System.out.println("Provide your PAN number");
        } else {
            this.accountBalance += money;
            System.out.println("Transection successful");
        }
    }
    public void withdrawMoney(int amount){
        if (amount > this.accountBalance){
            System.out.println("Invalid Transaction less balance in your account");
        } else {
            this.accountBalance  -= amount;
            System.out.println("Transection successful");
        }
    }

    @Override
   public String toString() {
        final StringBuilder sb = new StringBuilder("BankAccount{");
        sb.append("accountHolderName='").append(accountHolderName).append('\'');
        sb.append(", accountNumber='").append(accountNumber).append('\'');
        sb.append(", accountBalance=").append(accountBalance);
        sb.append('}');
        return sb.toString();
    }

    public static void main(String[] args) {
        BankAccount customer = new BankAccount("Ankit","7699969341",5000);
        customer.depositMoney(500000);
        customer.depositMoney(2000);
        customer.withdrawMoney(8000);
        customer.withdrawMoney(1000);
        System.out.println(customer);

    }
}
