import java.util.HashMap;

public class tapsiriq9 {
    public static void main(String[] args) {
        HashMap<String, Double> balansMap = new HashMap<>();
        balansMap.put("ABB-101", 1800.00);
        balansMap.put("ABB-102", 3200.50);
        balansMap.put("ABB-103", 950.75);

        String axtarilanHesab = "ABB-102";
        double balans = balansMap.get(axtarilanHesab);
        System.out.println(axtarilanHesab + " hesabının balansı: " + balans + " AZN");
    }
}