package applications;

import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDateTime;
public class Check{
    static LocalDateTime now = LocalDateTime.now();

    static Scanner input = new Scanner(System.in);
ArrayList list =new ArrayList();
    static ArrayList <String> allItems   = new ArrayList<>();
    static ArrayList<Double> prices = new ArrayList<>();
    static ArrayList<Integer> quantities = new ArrayList<>();
    static ArrayList<Double> pricesTotal = new ArrayList<>();
    static double overAll = 0;

    public static void main(String[] args){

    String customersName = getName();

    String answer = "";

    while(answer.equals(("yes"))){

        itemBought();
        System.out.println("Do you want to add more items? Enter yes/no");
        answer = input.nextLine();
         }
    
      System.out.println("All the items bought are " + allItems);
    
    overAll = addAllPrices(pricesTotal);

    System.out.println("What is your name: ");
    String cashierName = input.nextLine();

    System.out.println("How many discount will he get: ");
    int discount = input.nextInt();

    System.out.println("The total or overall prices for all items gotten is " + overAll);
    double VAT = (17.5/100) * overAll;
    System.out.println("The VAT to be paid is " + VAT);

    double customerBill = (overAll + VAT) - discount;
    System.out.println("The customer is to pay " + customerBill);

    System.out.print("--------------------------------------------------------------------------------\n");
    System.out.print("STORE NAME\t\t: SEMICOLON SUPERSTORES\n");
    System.out.print("BRANCH\t\t\t: BRANCH2\n");
    System.out.print("ADDRESS\t\t\t: SABO,YABA,HERBERT MACAULAY WAY\n");
    System.out.print("TELEPHONE NUMBER\t: 020345670834\n");
    System.out.println("Date: " + now);
    System.out.print("Cashier : " + cashierName + "\n");
    System.out.print("Customer name : " + customersName + "\n");
    System.out.print("---------------------------------------------------------------------------------\n");
    System.out.print("---------------------------------------------------------------------------------\n");
    System.out.print("ITEM\t\t\tPRICE\t\t\tQTY\t\t\tTOTAL(NGN)\n");
    System.out.print("----------------------------------------------------------------------------------\n");
    for(int print = 0; print < allItems.size(); print++){
        System.out.println(allItems.get(print) + "  \t\t\t" + prices.get(print) + "   \t\t\t" + quantities.get(print) + "  \t\t\t" + pricesTotal.get(print)); 
    }
    System.out.print("----------------------------------------------------------------------------------\n");
    System.out.print("----------------------------------------------------------------------------------\n");
    System.out.println("\t\t\t\t\t\t\tSUB TOTAL: " + overAll);
    System.out.println("\t\t\t\t\t\t\tDISCOUNT: " + discount);
    System.out.println("\t\t\t\t\t\t\tVAT@ 17.50%: " + VAT);
    System.out.print("----------------------------------------------------------------------------------\n");
    System.out.print("----------------------------------------------------------------------------------\n");
    System.out.println("\t\t\t\t\t\t\tBILL TOTAL: " + customerBill);
    
    System.out.print("-----------------------------------------------------------------------------------\n");
    System.out.print("-----------------------------------------------------------------------------------\n");
    System.out.println("\t\tTHIS IS NOT A RECEIPT KINDLY PAY " + customerBill);
    System.out.print("-----------------------------------------------------------------------------------\n");
    System.out.print("-----------------------------------------------------------------------------------\n");
    


    System.out.println("Enter the amount given to you by the customer");
    int moneyGiven = input.nextInt();

    double changeToBeCollected = moneyGiven - customerBill;
    double changeToBeDeposited = customerBill - moneyGiven;
    if(moneyGiven > customerBill){
    System.out.println("The balance to be collected is " + changeToBeCollected);
    }else{ 
    System.out.println("Insufficient amount given to be balanced " + changeToBeDeposited);
    }


    System.out.print("--------------------------------------------------------------------------------\n");
    System.out.print("STORE NAME\t\t: SEMICOLON SUPERSTORES\n");
    System.out.print("BRANCH\t\t\t: BRANCH2\n");
    System.out.print("ADDRESS\t\t\t: SABO,YABA,HERBERT MACAULAY WAY\n");
    System.out.print("TELEPHONE NUMBER\t: 020345670834\n");
    System.out.println("Date: " + now);
    System.out.print("Cashier : " + cashierName + "\n");
    System.out.print("Customer name : " + customersName + "\n");
    System.out.print("---------------------------------------------------------------------------------\n");
    System.out.print("---------------------------------------------------------------------------------\n");
    System.out.print("ITEM\t\t\tPRICE\t\t\tQTY\t\t\tTOTAL(NGN)\n");
    System.out.print("----------------------------------------------------------------------------------\n");
    for(int print = 0; print < allItems.size(); print++){
        System.out.println(allItems.get(print) + "  \t\t\t" + prices.get(print) + "   \t\t\t" + quantities.get(print) + "  \t\t\t" + pricesTotal.get(print)); 
    }
    System.out.print("----------------------------------------------------------------------------------\n");
    System.out.print("----------------------------------------------------------------------------------\n");
    System.out.println("\t\t\t\t\t\t\tSUB TOTAL: " + overAll);
    System.out.println("\t\t\t\t\t\t\tDISCOUNT: " + discount);
    System.out.println("\t\t\t\t\t\t\tVAT@ 17.50%: " + VAT);
    System.out.print("----------------------------------------------------------------------------------\n");
    System.out.print("----------------------------------------------------------------------------------\n");
    System.out.println("\t\t\t\t\t\t\tBILL TOTAL: " + customerBill);
    System.out.println("\t\t\t\t\t\t\tAMOUNT PAID: " + moneyGiven);
    System.out.println("\t\t\t\t\t\t\tBALANCE: " + changeToBeCollected);

    System.out.print("-----------------------------------------------------------------------------------\n");
    System.out.print("-----------------------------------------------------------------------------------\n");
    System.out.println("\t\tTHANK YOU FOR YOUR PATRONAGE");
    System.out.print("-----------------------------------------------------------------------------------\n");
    System.out.print("-----------------------------------------------------------------------------------\n");
    }


//}

// }


    public static String getName (){
        System.out.println("Enter the customer's name: ");
        String userName = input.nextLine().trim();
    
    while(!input.hasNextLine()){
    System.out.println("Invalid input,enter name: ");  
    userName = input.nextLine();      
            }
             return userName;
    }
       
    public static void itemBought(){
        System.out.println("What did the user buy: ");
        String item = input.nextLine();
        allItems.add(item);

        System.out.println("How many pieces: ");
        int numberOfPieces = input.nextInt();
        quantities.add(numberOfPieces);
        input.nextLine();

        System.out.println("How much per unit item? ");
        double pricePerItem = input.nextInt();
        prices.add(pricePerItem);


        double amountToPay = numberOfPieces * pricePerItem;
        System.out.println("The total price for " + item + "is " + amountToPay);
        pricesTotal.add(amountToPay);
        input.nextLine();
    }

    public static double addAllPrices(ArrayList<Double> pricesTotal){
        int sum = 0;
        for(int count = 0; count < pricesTotal.size() ; count++){
            sum += pricesTotal.get(count);
        }
            return sum;
    }

  
    
}



