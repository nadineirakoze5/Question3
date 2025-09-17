public class ATM {
    int amount;
    String checkNumber;
    String phoneNumber;

    public ATM(int amount, String checkNumber, String phoneNumber){
        this.amount = amount;
        this.checkNumber = checkNumber;
        this.phoneNumber = phoneNumber;
    }
    public void deposit(int amount){
        System.out.println("The amount deposited is " + amount);
    }

    public void deposit(String checkNumber, int amount){
        System.out.println("The amount deposited is " + amount + " and is " + checkNumber);
    }
    public void deposit(String phoneNumber, double amount){
        System.out.println("The amount deposited is  " + amount + " And is from this number " + phoneNumber);
    }
}
