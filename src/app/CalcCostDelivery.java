package app;

public class CalcCostDelivery {

    private final static double DELIVERY_PRICE = 7;
    private final CalcCostBase calcCostBase;

    public CalcCostDelivery(CalcCostBase calcCostBase) {
        this.calcCostBase = calcCostBase;
    }

    public double calcCost(Product product){
        return calcCostBase.calcCost(product) + DELIVERY_PRICE;
    }
}
