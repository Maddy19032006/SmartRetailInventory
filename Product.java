public class Product {

    int id;
    String name;
    String category;
    int openingStock;
    int unitsSold;
    int unitsReturned;
    int supplierLeadTime;
    double unitCost;
    double sellingPrice;

    public Product(int id, String name, String category,
                   int openingStock, int unitsSold,
                   int unitsReturned, int supplierLeadTime,
                   double unitCost, double sellingPrice) {

        this.id = id;
        this.name = name;
        this.category = category;
        this.openingStock = openingStock;
        this.unitsSold = unitsSold;
        this.unitsReturned = unitsReturned;
        this.supplierLeadTime = supplierLeadTime;
        this.unitCost = unitCost;
        this.sellingPrice = sellingPrice;
    }

    public int currentStock() {
        return openingStock - unitsSold + unitsReturned;
    }

    public double profit() {
        return (sellingPrice - unitCost) * unitsSold;
    }

    public double inventoryTurnover() {
        double averageInventory = openingStock / 2.0;
        return unitsSold / averageInventory;
    }

    public int predictedDemand() {
        return (openingStock + unitsSold + unitsReturned) / 3;
    }
}