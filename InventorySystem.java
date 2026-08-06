import java.io.*;
import java.util.*;

public class InventorySystem {

    public static void main(String[] args) throws Exception {

        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product(101,"Laptop","Electronics",100,60,5,7,50000,65000));
        products.add(new Product(102,"Phone","Electronics",120,80,3,5,20000,28000));
        products.add(new Product(103,"Chair","Furniture",150,40,2,10,1500,2500));
        products.add(new Product(104,"Table","Furniture",80,30,1,9,3500,5000));
        products.add(new Product(105,"Pen","Stationery",500,350,20,3,10,20));
        products.add(new Product(106,"Book","Stationery",300,150,5,4,100,180));

        Product highest = products.get(0);

        HashMap<String, Double> categoryProfit = new HashMap<>();

        System.out.println("PRODUCT DETAILS");

        for(Product p : products){

            System.out.println("--------------------------");

            System.out.println("Product : "+p.name);

            System.out.println("Current Stock : "+p.currentStock());

            System.out.println("Profit : "+p.profit());

            System.out.println("Inventory Turnover : "+p.inventoryTurnover());

            if(p.currentStock()<30){

                System.out.println("Immediate Reorder Required");

            }

            if(p.profit()>highest.profit()){

                highest=p;

            }

            categoryProfit.put(
                    p.category,
                    categoryProfit.getOrDefault(p.category,0.0)+p.profit()
            );
        }

        System.out.println("\nHighest Profit Product");

        System.out.println(highest.name+" -> "+highest.profit());

        System.out.println("\nCategory Wise Profit");

        for(String cat:categoryProfit.keySet()){

            System.out.println(cat+" : "+categoryProfit.get(cat));

        }

        Collections.sort(products,(a,b)->Double.compare(b.profit(),a.profit()));

        System.out.println("\nSorted by Profit");

        for(Product p:products){

            System.out.println(p.name+" "+p.profit());

        }

        FileWriter writer=new FileWriter("report.csv");

        writer.write("ID,Name,Category,CurrentStock,Profit,PredictedDemand\n");

        for(Product p:products){

            writer.write(
                    p.id+","
                            +p.name+","
                            +p.category+","
                            +p.currentStock()+","
                            +p.profit()+","
                            +p.predictedDemand()+"\n"
            );

        }

        writer.close();

        System.out.println("\nCSV Generated");

        BufferedReader br=new BufferedReader(new FileReader("report.csv"));

        br.readLine();

        System.out.println("\nTop Five Profitable Products");

        int count=0;

        String line;

        while((line=br.readLine())!=null && count<5){

            System.out.println(line);

            count++;

        }

        br.close();
    }
}