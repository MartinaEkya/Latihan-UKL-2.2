import java.util.Scanner;
public class soal4 {
    public static void main(String[] args) {
    Scanner inputan = new Scanner(System.in);
    int r, t;
    System.out.print("Masukan jari-jari : ");
    r = inputan.nextInt();
    System.out.print("Masukan tinggi : ");
    t = inputan.nextInt();
    double volume = Math.pow(r, 2) * Math.PI * t;
    System.out.println("Volume tabung = "+volume);
    inputan.close();
    }
}