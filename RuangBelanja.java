
import java.util.Scanner;

public class RuangBelanja {
    public static void main(String[] args) {
        int kasur=1,meja =5,kursi =10,selimut=2;
        double hargakasur =340000, hargameja=40000, hargakursi=20000, hargaselimut=35000;
        double total, bayar, Kembalian;

        total=(kasur*hargakasur)+(meja*hargameja)+(kursi*hargakursi)+(selimut*hargaselimut);
        System.out.println("Jumlah kasur yang dibeli "+kasur+ " dan meja "+meja+ " dan kursi "+kursi+ " dan selimut "+selimut);
        System.out.println("Total pembayaran "+total);
        Scanner input =  new Scanner (System.in);
        System.out.println("Masukkan pembayaran : ");
        bayar=input.nextDouble();
        Kembalian = bayar-total;
        System.out.println("===============================================");
        System.out.println("Kembalian anda adalah : "+Kembalian);
    }
}
