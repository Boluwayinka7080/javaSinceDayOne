package arrayFunctions;

import java.util.Scanner;

public class MultiFuelDispenser {
    static Scanner input = new Scanner(System.in);
    static int petrolPricePerLitre = 650;

    public static void main(String[] args) {
        getMenu();
    }

    public static void getMenu() {
        System.out.println("Welcome to the Dispenser");
        System.out.println("1. Petrol");
        System.out.println("2. Exit");
        System.out.print("Select an option: ");
        String choice = input.next();

        if (choice.equals("1")) {
            getPetrol();
        } else {
            System.out.println("Exiting...");
        }
    }

    public static void getPetrol() {
        String operation = """
                1. Litre
                2. Amount
                """;
        System.out.print(operation);
        System.out.print("Select operation option: ");
        String operationOption = input.next();

        getPrices(operationOption);
    }

    public static void getPrices(String operationOption) {
        switch (operationOption) {
            case "1":
                System.out.print("Enter how many litres you want to purchase: ");
                int litre = input.nextInt();

                while (litre <= 0 || litre > 50) {
                    System.out.print("Invalid quantity. Enter litres (1-50): ");
                    litre = input.nextInt();
                }

                int amountToPay = petrolPricePerLitre * litre;
                System.out.println("Your bill for petrol is: " + amountToPay);
                break;

            case "2":
                System.out.print("Enter amount you want to purchase: ");
                double amountToPurchase = input.nextDouble();

                double litreAmount = amountToPurchase / petrolPricePerLitre;
                System.out.printf("The litres bought is: %.2f L%n", litreAmount);
                break;

            default:
                System.out.println("Invalid operation option selected.");
                break;
        }
    }
}