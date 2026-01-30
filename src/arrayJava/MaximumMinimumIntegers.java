package arrayJava;

import java.util.Arrays;
public class MaximumMinimumIntegers{
    public static void main(String[] args){
    int[] integers = {15,13,11,12,19,26,23};
    int largest = integers[0];
    int smallest = integers[0];

    for(int count = 0; count < integers.length ; count++){
    if(integers[count] > largest){
    largest = integers[count];    
     
        }
    }
    
      for(int count = 0; count < integers.length ; count++){
    if(integers[count] < smallest){
    smallest = integers[count];    
     }
        }
    System.out.println("The maximum number is  " + largest);
    System.out.print("The minimum number is " + smallest);



}
    }
