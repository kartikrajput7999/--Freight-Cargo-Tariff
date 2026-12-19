
import java.util.Scanner;

public class FreightCargoTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Zone (N/S/E/W): ");
        char zone = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter Weight: ");
        double weight = sc.nextDouble();

        System.out.print("Hazardous? (Yes/No): ");
        boolean hazardous = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Priority? (Yes/No): ");
        boolean priority = sc.next().equalsIgnoreCase("Yes");

        double rate;

        switch (zone) {
            case 'N': rate = 12; break;
            case 'S': rate = 15; break;
            case 'E': rate = 18; break;
            case 'W': rate = 14; break;
            default:
                System.out.println("Invalid Zone");
                sc.close();
                return;
        }

        double base = weight * rate;
        double heavyFee = weight > 50 ? base * 0.10 : 0;
        double hazardFee = hazardous ? 500 : 0;

        double total = base + heavyFee + hazardFee;

        if (priority) {
            total *= 1.25;
        }

        System.out.printf("Zone Base Charge  : Rs %.2f%n", base);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total    : Rs %.2f%n", total);

        sc.close();
    }
}
