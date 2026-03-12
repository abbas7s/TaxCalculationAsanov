import java.math.BigDecimal;

public class TaxCalculationAsanov {

    public static void main(String[] args) {

        double netPriceAsanov = 9.99;
        double vatRateAsanov = 0.23;

        System.out.println("double:");

        double grossPriceAsanov = netPriceAsanov * (1 + vatRateAsanov);
        System.out.println("Gross price of one product: " + grossPriceAsanov);

        double totalGrossAsanov = grossPriceAsanov * 10000;
        System.out.println("Total gross value for 10,000 products: " + totalGrossAsanov);

        double totalNetAsanov = totalGrossAsanov / (1 + vatRateAsanov);
        System.out.println("Total net value calculated from gross: " + totalNetAsanov);

        System.out.println("-----------------------------------");


        System.out.println("BigDecimal:");

        BigDecimal netPriceBDAsanov = new BigDecimal("9.99");
        BigDecimal vatRateBDAsanov = new BigDecimal("0.23");
        BigDecimal vatMultiplierAsanov = BigDecimal.ONE.add(vatRateBDAsanov);

        BigDecimal grossPriceBDAsanov = netPriceBDAsanov.multiply(vatMultiplierAsanov);
        System.out.println("Gross price of one product: " + grossPriceBDAsanov);

        BigDecimal quantityAsanov = new BigDecimal("10000");

        BigDecimal totalGrossBDAsanov = grossPriceBDAsanov.multiply(quantityAsanov);
        System.out.println("Total gross value for 10,000 products: " + totalGrossBDAsanov);

        BigDecimal totalNetBDAsanov = totalGrossBDAsanov.divide(vatMultiplierAsanov, 2, BigDecimal.ROUND_HALF_UP);
        System.out.println("Total net value calculated from gross: " + totalNetBDAsanov);

        System.out.println("-----------------------------------");

        System.out.println("Conclusion:");
        System.out.println("Using double not professional");
        System.out.println("BigDecimal is more precise and professional");
    }
}