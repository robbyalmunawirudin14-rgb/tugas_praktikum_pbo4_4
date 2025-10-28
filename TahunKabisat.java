
package praktikum4;
import java.util.Scanner;
public class TahunKabisat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("masukan Tahun : ");
                int tahun = sc.nextInt();
        if (tahun % 4 == 0 && tahun % 100 != 0){
            System.out.println("Tahun Kabisat");
        }else{
            System.out.println("bukan tahun kabisat");
        }
    }
}
