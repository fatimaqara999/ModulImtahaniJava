import java.util.Scanner;

public class tapsiriq10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Birinci ədədi daxil edin: ");
        int birinci = scanner.nextInt();

        System.out.print("İkinci ədədi daxil edin: ");
        int ikinci = scanner.nextInt();

        try {
            int netice = birinci / ikinci;
            System.out.println("Nəticə: " + netice);
        } catch (ArithmeticException e) {
            System.out.println("XƏTA: Sıfıra bölmək olmaz!");
        }
    }
}