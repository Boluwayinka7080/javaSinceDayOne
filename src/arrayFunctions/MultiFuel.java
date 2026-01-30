package arrayFunctions;

import java.util.Scanner;
public class MultiFuel{
    static Scanner input = new Scanner(System.in);
    static int petrolPrice = 650;
    static int dieselPrice = 720;
    static int kerosenePrice = 550;
    static int gasPrice = 480;
    public static void main(String[] args){

        getMenu();
    }


    public static void getMenu(){

        String Menu = """
    1. Buy petroleum;
    2. Show Transactions;
    3. Exit;
    """;
        System.out.println(Menu);

        System.out.print("Select menu choice: ");
        String menuOptions = input.nextLine();

        switch(menuOptions){
            case "1":
                String petroleum = """
            1. Petrol => 650/litre;
            2. Diesel => 720/litre;
            3. Kerosene => 550/litre;
            4. Gas => 480/litre;
            """;

                System.out.print(petroleum);

                System.out.print("Enter petroleum option: ");
                String petroleumOption = input.nextLine();

                switch(petroleumOption){
                    case "1":
                        String petrolOptions = """
                    1. Litre;
                    2. Amount
                    3. Exit;
                    """;
                        System.out.print(petrolOptions);

                        System.out.print("Select operation: ");
                        String operations = input.nextLine();

                        switch(operations){
                            case "1":
                                double litreChoice = petrolPerLitre(operations);
                                double costPetrol = calculateCostPetrol(petrolOptions);
                                break;

                            case "2":
                                double amountChoice = petrolPerAmount(operations);
                                break;

//                            case "3":
//                            System.out.print(petroleum);
//                            petroleumOption = input.nextLine();
                            //                        switch(petroleum){}
                        }
//                            double calculateCostPetrol(petrolOptions);
//                            break;
//
//


                    case "2":
                        String dieselOptions = """
                    1. Litre;
                    2. Amount
                    3. Exit
                    """;
                        System.out.print(dieselOptions);

                        System.out.print("Select operation: ");
                        String dieselOperations = input.nextLine();

                        switch(dieselOperations){
                            case "1":
                                double dieselLitreChoice = dieselPerLitre(dieselOperations);
                                break;

                            case "2":
                                double dieselAmountChoice = dieselPerAmount(dieselOperations);
                                break;
                        }
//                            case "3":
//                            System.out.print(petroleum);
//                          petroleumOption = input.nextLine();  
                    case "3":
                        String keroseneOption = """
                    1. Litre;
                    2. Amount
                    3. Exit
                    """;
                        System.out.print(keroseneOption);

                        System.out.print("Select operation: ");
                        String keroseneOperations = input.nextLine();

                        switch(keroseneOperations){
                            case "1":
                                double keroseneLitreChoice = kerosenePerLitre(keroseneOperations);
                                break;

                            case "2":
                                double keroseneAmountChoice = kerosenePerAmount(keroseneOperations);
                                break;
                        }


                    case "4":
                        String gasOption = """
                    1. Litre;
                    2. Amount;
                    """;
                        System.out.print(gasOption);

                        System.out.print("Select operation: ");
                        String gasOperations = input.nextLine();

                        switch(gasOperations){
                            case "1":
                                double gasLitreChoice = gasPerLitre(gasOperations);
                                break;

                            case "2":
                                double gasAmountChoice = gasPerAmount(gasOperations);
                                break;

                        }
                }
            case "2":

        }
        ;
    }


    public static double petrolPerLitre(String operations){
        double litreToPurchase = 0;
        if(operations.equals("1")){
            System.out.print("Enter how many litres you want to purchase: ");
            litreToPurchase = input.nextInt();

            while(litreToPurchase < 1 || litreToPurchase > 50){
                System.out.print("Enter correct amount of litre: ");
                litreToPurchase = input.nextInt();
            }
        }
        return litreToPurchase ;
    }


    public static double petrolPerAmount(String operations){
        double amountToPurchase = 0;
        int petrolPerLitre = 650;
        if(operations.equals("2")){
            System.out.print("Enter how much you have to purchase: ");
            amountToPurchase = input.nextInt();

            while(amountToPurchase < petrolPerLitre){
                System.out.print("Enter appropriate amount to be able to purchase: ");
                amountToPurchase = input.nextInt();
            }

        }
        return amountToPurchase;
    }



    public static double dieselPerLitre(String dieselOperations){
        double litreOfDieselToPurchase = 0;
        if(dieselOperations.equals("1")){
            System.out.print("Enter how many litres of diesel you will like to purchase: ");
            litreOfDieselToPurchase = input.nextInt();

            while(litreOfDieselToPurchase < 1 || litreOfDieselToPurchase > 50){
                System.out.print("Enter correct amount of litres to purchase: ");
                litreOfDieselToPurchase = input.nextInt();

            }

        }
        return litreOfDieselToPurchase;
    }


    public static double dieselPerAmount(String dieselOperations){
        double amountOfDieseLToPurchase = 0;
        int dieselPrice = 720;
        if(dieselOperations.equals("2")){
            System.out.print("Enter how much you will like to purchase: ");
            amountOfDieseLToPurchase = input.nextInt();

            while(amountOfDieseLToPurchase < dieselPrice){
                System.out.print("Enter appropriate amount to be able to purchase: ");
                amountOfDieseLToPurchase = input.nextInt();
            }

        }
        return amountOfDieseLToPurchase;
    }



    public static double kerosenePerLitre(String keroseneOperations){
        double litreOfKeroseneToPurchase = 0;
        if(keroseneOperations.equals("1")){
            System.out.print("How many litres will you like to purchase: ");
            litreOfKeroseneToPurchase = input.nextInt();

            while(litreOfKeroseneToPurchase < 1 || litreOfKeroseneToPurchase > 50){
                System.out.print("Enter correct amount of litres to purchase: ");
                litreOfKeroseneToPurchase = input.nextInt();
            }

        }
        return litreOfKeroseneToPurchase;
    }


    public static double kerosenePerAmount(String keroseneOperations){
        double amountOfKeroseneToPurchase = 0;
        int kerosenePrice = 550;
        if(keroseneOperations.equals("2")){
            System.out.print("Enter how much you will like to purchase:");
            amountOfKeroseneToPurchase = input.nextInt();

            while(amountOfKeroseneToPurchase < kerosenePrice){
                System.out.print("Enter appropriate amount to be able to purchase: ");
                amountOfKeroseneToPurchase = input.nextInt();
            }
        }
        return amountOfKeroseneToPurchase;
    }

    public static double gasPerLitre(String gasOperations){
        double litreOfGasToPurchase = 0;
        if(gasOperations.equals("1")){
            System.out.print("How many litres will you like to purchase: ");
            litreOfGasToPurchase = input.nextInt();

            while(litreOfGasToPurchase < 1 || litreOfGasToPurchase > 50){
                System.out.print("Enter correct amount of litres");
                litreOfGasToPurchase = input.nextInt();
            }

        }
        return litreOfGasToPurchase;
    }


    public static double gasPerAmount(String gasOperations){
        double amountOfGasToPurchase = 0;
        int gasPrice = 480;
        if(gasOperations.equals("2")){
            System.out.print("Enter how much you will like to purchase:");
            amountOfGasToPurchase = input.nextInt();

            while(amountOfGasToPurchase < gasPrice){
                System.out.print("Enter appropriate amount to be able to purchase: ");
                amountOfGasToPurchase = input.nextInt();
            }
        }
        return amountOfGasToPurchase;
    }

    public static double calculateCostPetrol(String petrolOptions) {
        int amountToPay = 0;
        if (petrolOptions.equals("1")) {
            double petrolPerLitre = petrolPerLitre (petrolOptions);
            amountToPay = (int) (petrolPerLitre * petrolPrice);
            System.out.print("You are to pay " + amountToPay + " for your petrol");
        }
        return amountToPay;
    }


//        }else if (operations.equals("2")){
//        System.out.print("Enter the amount or price of fuel you want to purchase: ");
//        amountToPurchase = input.nextInt();
//
//        }else{
//        System.out.print("Invalid choice, enter the correct option: ");
//        operations = input.nextLine();
//        }







}