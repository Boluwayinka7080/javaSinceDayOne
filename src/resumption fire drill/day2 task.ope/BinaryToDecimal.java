import java.util.Scanner;
    public class BinaryToDecimal{
    public static void main(String[] args){
    int binary = 5;

    System.out.print(binaryToDecimal(binary));
}

public static int binaryToDecimal(int binary){
    if(binary <0 ){
    binary *= -1;
    }
    String number = binary + "";
    int calculate = 0;
    for(int count = 0 ; count < number.length() ; count++){
    calculate += (binary % 10) * Math.pow(2,count);
    binary /= 10;
    } 
     return calculate;
         }
}
