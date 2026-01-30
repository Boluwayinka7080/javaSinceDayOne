package arrayJava;

import java.util.Arrays;
public class ArrayOfIntegers2{
    public static void main(String[] args){
    int[] integers = {2,3,11,13,6,8,9};
    int smallest = integers[0];

    for(int count = 0; count < integers.length ; count++){
    if(integers[count] < smallest){
    smallest = integers[count];    
     
        }
   
    
    }
    
    System.out.print("THe smallest number is " + smallest);


}
    }
