package app;

public class Product {

    private final String name;
    private final int quota;
    private final double price;

    public Product(String name, int quota, double price){
        this.name = name;
        this.quota = quota;
        this.price = price;
    }

    public String getName(){
        return name;
    }

    public int getQuota(){
        return quota;
    }

    public double getPrice(){
        return price;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Product: ");
        sb.append(name);
        sb.append(", quota is ");
        sb.append(quota);
        sb.append(" ");
        sb.append(Constants.MEASURE);
        sb.append(", price is ");
        sb.append(Constants.CURRENCY);
        sb.append(" ");
        sb.append(price);
        sb.append(".");
        return sb.toString();
    }
}
