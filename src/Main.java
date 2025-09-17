//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
     ATM myAtm = new ATM(5000, "Confirmed", "0788888888");
     myAtm.deposit(5000);
     myAtm.deposit("Confirmed", 4000);
     myAtm.deposit("0788888", 3000.7);
    }
}