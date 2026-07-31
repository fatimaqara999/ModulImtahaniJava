import java.util.Scanner;

public class tapsiriq3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Kredit balınızı daxil edin (0-850): ");
        int kreditBali = scanner.nextInt();

        if (kreditBali < 300) {
            System.out.println("Status: AŞAĞI - Kredit verilmir.");
        } else if (kreditBali < 650) {
            System.out.println("Status: ORTA - Məhdud kredit verilə bilər.");
        } else {
            System.out.println("Status: YÜKSEK - Kredit təsdiqləndi!");
        }
    }
}