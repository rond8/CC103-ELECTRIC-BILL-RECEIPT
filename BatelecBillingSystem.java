import java.util.Scanner;

public class BatelecBillingSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("     BATELEC ELECTRIC BILLING SYSTEM      ");
        System.out.println("         SERVING BATANGAS CONSUMERS        ");
        System.out.println("==========================================");
        System.out.print("Account Number: ");
        String accountNo = input.nextLine();
        System.out.print("Consumer Name : ");
        String name = input.nextLine();
        
        System.out.print("Present Reading (kWh) : ");
        double presReading = input.nextDouble();
        System.out.print("Previous Reading (kWh): ");
        double prevReading = input.nextDouble();
        
        double kwhUsed = presReading - prevReading;

        System.out.println("\nSelect Consumer Type:");
        System.out.println("1. Residential");
        System.out.println("2. Senior Citizen (Qualified)");
        System.out.print("Choice: ");
        int type = input.nextInt();

        double genRate = 6.8521;
        double transSysRate = 0.8124;
        double sysLossRate = 0.5231;
        
        double distSysRate = 1.2541;
        double supplyCustRate = 45.00;
        double meteringCustRate = 5.00;
        
        double univMissRate = 0.1548;
        double univEnvRate = 0.0025;
        
        double vatRate = 0.12;

        double seniorDiscount = 0;
        String consumerTypeStr = "RESIDENTIAL";

        switch (type) {
            case 2:
                consumerTypeStr = "SENIOR CITIZEN";
                if (kwhUsed <= 100) {
                    seniorDiscount = (kwhUsed * (genRate + transSysRate + distSysRate)) * 0.05;
                }
                break;
            default:
                consumerTypeStr = "RESIDENTIAL";
                break;
        }

        double genCharge = kwhUsed * genRate;
        double transCharge = kwhUsed * transSysRate;
        double sysLossCharge = kwhUsed * sysLossRate;
        
        double distCharge = kwhUsed * distSysRate;
        double fixedCharges = supplyCustRate + meteringCustRate;
        
        double universalCharges = (kwhUsed * univMissRate) + (kwhUsed * univEnvRate);
        
        double totalBeforeTax = genCharge + transCharge + sysLossCharge + distCharge + fixedCharges + universalCharges;
        double taxAmount = totalBeforeTax * vatRate;

        double lifelineDiscount = (kwhUsed <= 20) ? (totalBeforeTax * 0.50) : 0;

        double currentBill = (totalBeforeTax + taxAmount) - (lifelineDiscount + seniorDiscount);
        double penalty = currentBill * 0.05;
        double afterDueDate = currentBill + penalty;

        System.out.println("\n\n          B A T E L E C");
        System.out.println("    BATANGAS ELECTRIC COOPERATIVE, INC.");
        System.out.println("           OFFICIAL BILLING");
        System.out.println("------------------------------------------");
        System.out.println("Account #: " + accountNo);
        System.out.println("Name     : " + name.toUpperCase());
        System.out.println("Type     : " + consumerTypeStr);
        System.out.println("KWH Used : " + kwhUsed);
        System.out.println("------------------------------------------");

        System.out.println("CHARGES BREAKDOWN");
        System.out.printf("  Generation Charge      : %10.2f\n", genCharge);
        System.out.printf("  Transmission Charge    : %10.2f\n", transCharge);
        System.out.printf("  System Loss            : %10.2f\n", sysLossCharge);
        System.out.printf("  Distribution Charge    : %10.2f\n", distCharge);
        System.out.printf("  Fixed Monthly Charges  : %10.2f\n", fixedCharges);
        System.out.printf("  Universal Charges      : %10.2f\n", universalCharges);
        System.out.printf("  VAT (12%%)               : %10.2f\n", taxAmount);

        if (lifelineDiscount > 0 || seniorDiscount > 0) {
            System.out.println("DISCOUNTS/SUBSIDIES");
            if (lifelineDiscount > 0) 
                System.out.printf("  Lifeline Discount      : %10.2f-\n", lifelineDiscount);
            if (seniorDiscount > 0)
                System.out.printf("  Senior Citizen Disc.   : %10.2f-\n", seniorDiscount);
        }

        System.out.println("------------------------------------------");
        System.out.printf("NET AMOUNT DUE           : PHP %,10.2f\n", currentBill);
        System.out.printf("AMOUNT AFTER DUE DATE    : PHP %,10.2f\n", afterDueDate);
        System.out.println("------------------------------------------");
        System.out.println("    Please pay at any accredited center.  ");
        System.out.println("==========================================");

        input.close();
    }
}
