import java.util.Scanner;
import java.util.Arrays;
public class BaseTwo{
    public static void main(String[] args){
    int number = 5;
    int binary = 101;
    char letter = 'a';
    int[][] array = {{2,3,4},{5,6,5}};
//    int number = "1010";
    int denominator = 3;
    int numerator = 2;

//    int result = convertBase2ToBase10(number);

//    System.out.println("Number in base 2 to base 10 = " + result);
    System.out.println(decimalToTwo(number));
    System.out.println(binaryToDecimal(binary));
//    System.out.println(largestSum(array));
//    System.out.print(reverseWord(name));
//    System.out.print(raiseToPower(denominator,numerator));

    }
 
public static String decimalToTwo(int number){
    String remainder = "";
    while(number != 0){
    remainder = (number % 2 + "" + remainder);
    number = number/2;
        }
        return remainder;
    }



//
public static int binaryToDecimal(int binary){
    int sum = 0;
    int calcualate = 0;
    for(int count = 0 ; count < binary.length ; count++){
    calcualate = binary * (Math.pow(2,binary[count]));
    sum += calculate;
    } 
     return sum;
         }
//
//
//
//public static int []largestSum(int[][] array){
//    int count = 0;
//    int counter = 0;
//    int sum1 = 0;
//    int sum2 = 0;
//    for(count = 0; count < array.length ; count++){
//        
//
//
//
//
//
//
//public static String reverseWord(String name){
//    char[] alphabet = name.toCharArray();
//    System.out.print("Enter any alphabet to chabge in word: ");
//    String alpha = input.nextLine();
//
//    for(int count = 0; count < alphabet.length ; count++){}
//    }
//
//    public static int raiseToPower(int denominator, int numerator){
//        int result = 0;
//        for( int index = 0; index <= numerator; index++){
//            result = denominator * index;
//    
//        }
//        return result;
//    }
//
//
//}}
//    public static int convertBase2ToBase10(String number){
//        int lengthOfNumber = number.length();
//        int result = 0;
//        int temNumber = 0;
//
//        for(int index = lengthOfNumber - 1 ; index >= 0; index--){
//            System.out.println("Value: " + index);
//              temNumber  = Integer.valueOf(number.charAt(index) - '0');
//              System.out.println(temNumber);
//              System.out.println("Result: " + result);
//            result = (temNumber * (raiseToPower(2, index))) + result;           
//        }
//        return result;
//    }
//
//
}
