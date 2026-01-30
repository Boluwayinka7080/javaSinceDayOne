package controlStatements;

public class TabularOutput{
    public static void main(String[] args){
        int number = 0;

        int triple = (int)Math.pow(number,3);

        for(number  = 0; number <= 5; number ++){
            System.out.print(number + " " );
        }

        int square = number * number;
        for(int counter = 0; counter <= square ; counter++){
            System.out.print(counter + "");
        }


        for(int counter = 0; counter <= triple ; counter++){
            System.out.print(counter + "");
        }

    
    }
}
