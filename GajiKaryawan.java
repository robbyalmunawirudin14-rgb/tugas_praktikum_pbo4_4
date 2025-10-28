
package praktikum4;
import java.util.Scanner;
public class GajiKaryawan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukan NIK : ");
        int nik = sc.nextInt();
        System.out.print("Masukan Nama : ");
        String nama = sc.next();
        System.out.print("Masukan Golongan : ");
        int gol = sc.nextInt();
        System.out.print("Masukan Jumlah Anak : ");
        int anak = sc.nextInt();
        int gajipokok = 0;
        if (gol==1) {
            gajipokok =1200000;
        System.out.println("status = Menikah");
        }
        if (gol==2){
            gajipokok =1500000;
            System.out.println("status = Belum Menikah");
        }
        if (gol==3) {
            gajipokok =1750000;
            System.out.println("status = Cerai");
        }
        if (gol==4){
            gajipokok =2000000;
            System.out.println("status = Menikah dan punya anak");
        }
        double tunjanganI = 0.1*gajipokok;
        double tunjanganA = 0.05*gajipokok*anak;
        double total = gajipokok+tunjanganI+tunjanganA;
        
        System.out.println("Total gaji :" + total);
    }
}
