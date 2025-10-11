
package tancontian_thirdexamination;

import java.util.Scanner;


public class Tancontian_ThirdExamination {

 
    public static void main(String[] args) {
        INVENTORY Inventory = new INVENTORY();
        Scanner scr = new Scanner(System.in);

        while (true) {
            System.out.println("\nSari-Saring Reason to Buy Store Menu:");
            System.out.println("[1] - Add Product");
            System.out.println("[2] - Sell Product");
            System.out.println("[3] - View Inventory");
            System.out.println("[4] - Display Top Selling Products");
            System.out.println("[5] - Exit");
            System.out.println("\n");
            

            System.out.print("Input your choice: ");
            int choice = scr.nextInt();
         
        switch (choice) {
                case 1: 
                    System.out.print("Input the product name: ");
                    String ProductName = scr.next();
                    System.out.print("Input the product price: ");
                    double ProductPrice = scr.nextDouble();
                    Inventory.AddPRODUCTS(ProductName, ProductPrice);
                   break;
                   
                case 2: 
                    System.out.print("Input the product to sell: ");
                    String SellProductName = scr.next();
                    System.out.print("Input the quantity to sell: ");
                    int SellQuantity = scr.nextInt();
                    Inventory.SellProduct(SellProductName, SellQuantity);
                    break;
                    
                case 3 : 
                    Inventory.ViewInventory();
                    break;
                    
                case 4 : 
                    Inventory.DisplayTopSellingProducts();
                    break;
                case 5 :
                    System.out.println("Exit");
                    return;
                default:
                    System.out.println("Invalid choice");
            }    
        }
    }
}