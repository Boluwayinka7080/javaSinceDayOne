package sinceDayOne;

public class Digitsum{
   public static void main(String[] args){
    System.out.print(numberSum(5555));
    } 

public static int numberSum(int number){
   
        int sum = 0;
        int sumdigits = 0;

        while(number > 0){

        sumdigits = number % 10;

        sum += sumdigits;

        number = number/10;
     
        
       
        }
            return sum;
        }

        


}













