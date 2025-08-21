public class CheckingAccount {
    public double balance;
    public String name;

    public void deposit(int x){
        balance += x;
    }
    public void withdraw(double amount) {
        if (amount < 0) {
            System.out.println("Penarikan Saldo Gagal: !!Jumlah penarikan tidak boleh negatif!!");
        } else if (amount > balance) {
            System.out.println("Penarikan Saldo Gagal: !!Saldo tidak mencukupi untuk menarik!! " + amount);
        } else {
            balance -= amount;
            System.out.println("Penarikan berhasil sebesar " + amount);
            System.out.println("Saldo baru: " + balance);
        }
    }
 }