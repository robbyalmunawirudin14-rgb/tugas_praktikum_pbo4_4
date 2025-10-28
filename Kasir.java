
package praktikum4;
import java.util.Scanner;
public class Kasir {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Apakah member? (y(true)/n(false): ");
    boolean member = sc.nextBoolean();
    System.out.print("Total Belanja: ");
    double total = sc.nextDouble();
    double diskon = 0;

    if (member=true) {
        if (total > 500000) diskon = 50000;
        else if (total > 100000) diskon = 15000;
    } else {
        if(total > 100000) diskon = 10000;
    }

    double bayar = total - diskon;
    System.out.print("Bayar uang: ");
    double bayarUang = sc.nextDouble();
    double kembali = bayarUang - bayar;

    System.out.println("Diskon: " + diskon);
    System.out.println("Kembalian: " + kembali);
}
    }

