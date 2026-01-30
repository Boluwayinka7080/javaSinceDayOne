package controlStatements;

import java.util.Scanner;
public class TaxCalculator{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name  = input.nextLine();

        System.out.println("Enter your earning amount: ");
        int earning = input.nextInt();

        int minimumEarning = 30000;
        double minimumTaxRate = 0.15;
        double maximumTaxRate = 0.20;

        if(earning <= minimumEarning){
            double minCitizenTax = earning * minimumTaxRate;
            System.out.println("Your tax amount to be paid is " + minCitizenTax);
        }
        else{
            double maxCitizenTax = earning * maximumTaxRate;
            System.out.println("Your tax amount to be paid is " + maxCitizenTax );
        }


    }





}
