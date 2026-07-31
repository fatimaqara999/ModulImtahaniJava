public class tapsiriq5 {
    public static void main(String[] args) {
        double[] balanslar = {1200.50, 3400.00, 850.75, 5600.25, 2100.00};

        double enYuksek = balanslar[0];
        for (int i = 1; i < balanslar.length; i++) {
            if (balanslar[i] > enYuksek) {
                enYuksek = balanslar[i];
            }
        }

        System.out.println("Ən yüksək balans: " + enYuksek + " AZN");
    }
}