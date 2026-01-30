import java.util.Arrays;
public class sumArrays{
    public static void main(String[] args){
    int[][] array = {{2,5,4,4},{5,1,3}, {2,3,1}};
     System.out.print(sortLargest(array));


}
public static int sortLargest(int[][] array){
        int sum [] = new int [array.length]; 
        int add = 0;   
    for(int count = 0; count < array.length ; count++){
    
        for(int counter = 0; counter < array[count].length ; counter++){
        sum[count] += array[count][counter];
        }
    }
        int largest = 0;
        for(int index = 0; index < sum.length ; index++){
        if(sum[index] > largest){
        largest = sum[index];
            }
        }
        return largest;
    }



}
