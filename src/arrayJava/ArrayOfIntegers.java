package arrayJava;

import java.util.Arrays;
public class ArrayOfIntegers{
    public static void main(String[] args){
    int[] integers = {2,3,11,13,6,8,9};
    int largest = integers[0];

    for(int count = 0; count < integers.length ; count++){
    if(integers[count] > largest){
    largest = integers[count];    
     
        }
   
    
    }
    
    System.out.print("The largest number is  " + largest);


}
    }
