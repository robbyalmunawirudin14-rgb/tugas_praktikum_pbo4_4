
package praktikum4;
import java.util.Scanner;
public class NamaHari {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukan angka 1-7 :");
        int angka=sc.nextInt();
        
        switch (angka) {
            case 1:
                System.out.println("senin");
                break;
            case 2:
                System.out.println("selasa");
                break;
                case 3:
                System.out.println("rabu");
                break;
                case 4:
                System.out.println("kamis");
                break;
                case 5:
                System.out.println("jum'at");
                break;
                case 6:
                System.out.println("sabtu");
                break;
                case 7:
                System.out.println("minggu");
                break;
            default:
                System.out.println("ANGGKA TIDAK SESUAI!!!");
        }
        
    }
}
