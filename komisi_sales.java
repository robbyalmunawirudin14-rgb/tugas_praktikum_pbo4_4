
package praktikum4;
import java.util.Scanner;
public class komisi_sales {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Total penjualan : ");
        double penjualan = sc.nextDouble();
        double pendapatan = 0;
        
        if (penjualan > 2000000 && penjualan<5000000) {
            pendapatan = penjualan*0.15+200000;
        }else if (penjualan > 5000000 && penjualan < 1000000){
            pendapatan = penjualan*0.20+300000;
        }else if(penjualan <= 2000000){
        pendapatan = penjualan*0.10+100000;
        }
        System.out.println("pendapatan Sales : "+pendapatan);
    }
}
