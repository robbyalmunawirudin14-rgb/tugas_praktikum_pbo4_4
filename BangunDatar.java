
package praktikum4;
import java.util.Scanner;
public class BangunDatar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Persegi");
    System.out.println("2. Segitiga");
    System.out.println("3. Lingkaran");
    System.out.println("4. Trapesium");
    System.out.println("5. Layang layang");
    System.out.print("Pilih: ");
    int pilih = sc.nextInt();

    double luas = 0;

    switch(pilih) {
        case 1:
            System.out.print("Sisi: ");
            double s = sc.nextDouble();
            luas = s * s;
            break;
        case 2:
            System.out.print("Alas: ");
            double a = sc.nextDouble();
            System.out.print("Tinggi: ");
            double t = sc.nextDouble();
            luas = 0.5 * a * t;
            break;
        case 3:
            System.out.print("Jari jari: ");
            double r = sc.nextDouble();
            luas = 3.14 * r * r;
            break;
        case 4:
            System.out.print("Sisi atas: ");
            double at = sc.nextDouble();
            System.out.print("Sisi bawah: ");
            double b = sc.nextDouble();
            System.out.print("Tinggi: ");
            double tt = sc.nextDouble();
            luas = 0.5 * (at + b) * tt;
            break;
        case 5:
            System.out.print("Diagonal 1: ");
            double d1 = sc.nextDouble();
            System.out.print("Diagonal 2: ");
            double d2 = sc.nextDouble();
            luas = 0.5 * d1 * d2;
            break;
    }

    System.out.println("Luas: " + luas);
}

    }

