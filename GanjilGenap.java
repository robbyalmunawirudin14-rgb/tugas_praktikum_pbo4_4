
package praktikum4;
import java.util.Scanner;
public class GanjilGenap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("masukan angka : ");
        int angka = sc.nextInt();
        if (angka%2 == 0) {
            System.out.println("ini angka genap");
        }else{
            System.out.println("ini angka ganjil");
        }
    }
}
