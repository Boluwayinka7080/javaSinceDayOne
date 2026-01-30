package arrayJava;

import java.util.Arrays;
public class SumOfArrays{
    public static void main(String[] args){
    int[] integers = {2,3,11,13,6,8,9};
    int sum = 0;

    for(int count = 0; count < integers.length ; count++){
    sum +=  integers[count];
     
        }
   
    
    
    
    System.out.print("The sum of all the elements is " + sum);


}
    }
