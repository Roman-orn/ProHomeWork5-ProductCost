package app;

public class Main {

    void main(String[] args){

        String[] data = getData();

        Product product = new Product(data[0],
                Integer.parseInt(data[1]),
                Double.parseDouble(data[2]));

        CalcCostBase costBase = new CalcCostBase();
        double baseCost = costBase.calcCost(product);

        CalcCostDelivery costDelivery = new CalcCostDelivery(costBase);
        double deliveryCost = costDelivery.calcCost(product);

        String baseOutput = String.format("%s\nCost is %s %.2f.", product, Constants.CURRENCY, baseCost);
        String deliveryOutput = String.format("%s\nCost is %s %.2f.", product, Constants.CURRENCY, deliveryCost);

        getOutput(baseOutput);
        getOutput(deliveryOutput);
    }

    public static String[] getData() {
        return new String[] {"abc", "5", "2.5"};
    }

    public static void getOutput(String output) {
        System.out.println(output);
    }
}
