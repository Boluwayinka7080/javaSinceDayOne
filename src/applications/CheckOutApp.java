package applications;

import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDateTime;
public class CheckOutApp{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);

    ArrayList <String> allItems   = new ArrayList<>();
    ArrayList<Integer> prices = new ArrayList<>();
    ArrayList<Integer> quantities = new ArrayList<>();
    ArrayList<Integer> pricesTotal = new ArrayList<>();
    
   
    LocalDateTime now = LocalDateTime.now();

    System.out.print("**********************************************\n");
    System.out.print("STORE NAME\t\t: SEMICOLON SUPERSTORES\n");
    System.out.print("BRANCH\t\t\t: BRANCH2\n");
    System.out.print("ADDRESS\t\t\t: SABO,YABA,HERBERT MACAULAY WAY\n");
    System.out.print("TELEPHONE NUMBER\t: 020345670834\n");
    System.out.println(now);
    System.out.print("***********************************************\n");


    System.out.print("Enter customers name: ");
    String name = input.nextLine();
    String result = name.substring(0,1).toUpperCase() + name.substring(1);
    System.out.println(result);

//    if(result.matches("[a-zA-Z]+")){
//    System.out.println(result);
//      }else{
//    System.out.println("Invalid input " + "Enter correct name");
//    String correctName = input.nextLine();
//    }

   
    System.out.print("Enter the item the user got: ");
    String item = input.nextLine();
    allItems.add(item);

    System.out.println("How many pieces of the item was bought: ");
    int itemAmount = input.nextInt();
    quantities.add(itemAmount);

    System.out.println("How much per unit of the item: ");
    int price = input.nextInt();
     prices.add(price);
    input.nextLine();
//    pricesTotal.add(price);

    int amountToPay = itemAmount * price;
    System.out.println("The total amount you are to pay for the " + item + " the user got is " + amountToPay);

    pricesTotal.add(amountToPay);

    System.out.println("Do you want to add more items Enter yes or no: ");
    String answer = input.nextLine();
    
    int sum = 0;
    while(answer.equals("yes")){
  
   
    System.out.println("Enter the item you want to add: ");
    String newItem = input.nextLine();
    allItems.add(newItem);
    
   

    System.out.println("Enter the amount of items the user got: " );
    int amountOfItems = input.nextInt();
 
    quantities.add(amountOfItems);
    

    System.out.println("Enter the price of the new item  added to cart! ");
    int itemPrice = input.nextInt();
    input.nextLine();
    prices.add(itemPrice);
    
    int amountToPay2 = amountOfItems * itemPrice;
    System.out.println("The amount to pay for the new item is " + amountToPay2);
    System.out.println("All the items added to the cart are " + allItems);

    sum += amountToPay2;
    
    
    pricesTotal.add(amountToPay2);
   
    System.out.println("Do you want to add more items: ");
    answer = input.nextLine();

        }
 
    System.out.println("The overall price is " + pricesTotal);
    double addAllPrices = 0; 
    for(int count = 0; count < pricesTotal.size() ; count++){
    addAllPrices += pricesTotal.get(count);
//    int overallPrice = addAllPrices.get(addAllPrices.size() - 1);
   
    }
     System.out.println("The total amount of all the items you bought is " +  addAllPrices);
   

    System.out.println("What is your name: ");
    String cashierName = input.nextLine();
    System.out.println("How many discount will he get");
    int discount = input.nextInt();


    double VAT = (17.5/100) * addAllPrices;
    System.out.println("The VAT to be paid is " + VAT);

    double customerBill = (addAllPrices + VAT) - discount;
    System.out.println("The customer is to pay " + customerBill);

    System.out.println("Enter the amount given to you by the customer");
    int moneyGiven = input.nextInt();

    double changeToBeCollected = moneyGiven - customerBill;
    double changeToBeDeposited = customerBill - moneyGiven;
    if(moneyGiven > addAllPrices){
    System.out.println("The balance to be collected is " + changeToBeCollected);
    }else{ 
    System.out.println("Insufficient amount given to be balanced " + changeToBeDeposited);
    }


    
    System.out.print("**********************************************\n");
    System.out.print("STORE NAME\t\t: SEMICOLON SUPERSTORES\n");
    System.out.print("BRANCH\t\t\t: BRANCH2\n");
    System.out.print("ADDRESS\t\t\t: SABO,YABA,HERBERT MACAULAY WAY\n");
    System.out.print("TELEPHONE NUMBER\t: 020345670834\n");
    System.out.println(now);
    System.out.println(cashierName);
    System.out.println(result);
    System.out.print("****************************************************************************\n");
    System.out.print("****************************************************************************\n");
    System.out.print("ITEM\t\t\tPRICE\t\t\tQTY\t\t\tTOTAL(NGN)\n");
    System.out.print("****************************************************************************\n");
   
    for(int print = 0; print < allItems.size(); print++){
        System.out.println(allItems.get(print) + "  \t\t\t" + prices.get(print) + "   \t\t\t" + quantities.get(print) + "  \t\t\t" + pricesTotal.get(print)); 
    }
    System.out.print("****************************************************************************\n");
    System.out.println("\t\t\t\t\t\t\tSUB TOTAL: " + addAllPrices);
    System.out.println("\t\t\t\t\t\t\tDISCOUNT: " + discount);
    System.out.println("\t\t\t\t\t\t\tVAT@ 17.50%: " + VAT);
    System.out.print("****************************************************************************\n");
    System.out.print("****************************************************************************\n");
    System.out.println("\t\t\t\t\t\t\tBILL TOTAL: " + customerBill);
    System.out.println("\t\t\t\t\t\t\tAMOUNT PAID: " + moneyGiven);
    System.out.println("\t\t\t\t\t\t\tBALANCE: " + changeToBeCollected);

    System.out.print("****************************************************************************\n");
    System.out.print("****************************************************************************\n");
    System.out.println("\t\tTHANK YOU FOR YOUR PATRONAGE");
    }


}
