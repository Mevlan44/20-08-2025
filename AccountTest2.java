
import java.util.Scanner;
public class AccountTest2 {
    public static void main(String[] args) {
        double saldo;
        CheckingAccount akun1 = new CheckingAccount();
        Scanner input = new Scanner(System.in);

        akun1.name = "Mevlana";
        akun1.balance = 100000.0;

        System.out.println("Customer Name: " + akun1.name);
        System.out.println("Saldo: " + akun1.balance); 
        System.out.print("Masukkan jumlah penarikan: ");
        saldo = input.nextDouble();
        System.out.println("___________________________________________");
        akun1.withdraw(saldo);
        System.out.println("___________________________________________");
        System.out.println("Saldo Sekarang: " + akun1.balance);
        input.close();
    }
}