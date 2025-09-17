public class ATM {

    public void deposit(int amount){
        System.out.println("The amount deposited is " + amount);
    }

    public void deposit(String checkNumber, int amount){
        System.out.println("The amount deposited is " + amount + " and is from this check " + checkNumber);
    }
    public void deposit(String phoneNumber, double amount){
        System.out.println("The amount deposited is  " + amount + " And is from this number " + phoneNumber);
    }
}
