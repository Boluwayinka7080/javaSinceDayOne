package arrayJava;

import java.util.Arrays;
public class TotalOfEvenArrays{
    public static void main(String[] args){
    int[] integers = {11,12,15,18,22,27,33};
    int count = 0;
    int amount = 0;

    for( count = 0; count < integers.length ; count++){
    if(integers[count] % 2 == 0){
    amount++;
    
}
//    integers[count]++;
    
    
        }
    System.out.print(amount);
    
    
    
    


}
    }
