import java.util.Scanner;

public class tapsiriq2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Pul məbləğini daxil edin (onluq): ");
        double pulMeblegi = scanner.nextDouble();

        int tamMebleg = (int) pulMeblegi;
        System.out.println("Tam ədəd: " + tamMebleg + " AZN");
    }
}