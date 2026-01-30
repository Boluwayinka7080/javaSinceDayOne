import java.util.Scanner;
import java.util.Arrays;
public class FireDrill2{
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args){
    int [] numberss = {2,4,5,6,8,9};
    
//    System.out.println(Arrays.toString(taskOne()));
//    taskTwo();
//    taskThree();
    System.out.println(Arrays.toString(taskFour(numberss)));
    System.out.println(Arrays.toString(taskFive(numberss)));
    System.out.println(Arrays.toString(taskSix(numberss)));
    System.out.println(Arrays.toString(taskSeven(numberss)));
    System.out.println(taskEight(numberss));
    System.out.println(taskNine(numberss));
    System.out.println(sort(numberss));

    }

public static int[] taskOne(){
int[] array = new int[10];

for(int count = 0 ; count < 10 ; count++){
System.out.print("Enter 10 scores of choice: ");
int number = input.nextInt();
 array[count] = number;
    }
    return array;
   }



public static void taskTwo(){
int[] array = new int[10];
int count = 0;
for(count = 0 ; count < 10 ; count++){
System.out.print("Enter 10 scores: ");
int number = input.nextInt();
 array[count] = number;
}
    for(int counter = 0; counter < array.length ; counter++){
    System.out.println(array[counter]);
        }
    }



public static void taskThree(){
int[] array = new int[10];
int count = 0;
for(count = 0 ; count < 10 ; count++){
System.out.print("Enter 10 scores: ");
int number = input.nextInt();
 array[count] = number;
}
    for(int counter = 0; counter < array.length ; counter++){
    System.out.println(array[counter] + " ");
        }
    }



public static int[] taskFour(int[] numberss){
int [] even = new int[numberss.length/2];
int replace = 0;

for(int count = 0; count < numberss.length ; count++){
    if(count % 2 == 0){
    replace = numberss[count];
    }
        even[count/2] = replace;
}
    return even;
    }

    
public static int[] taskFive(int[] numberss){
int [] odd = new int[numberss.length/2];
int place = 0;

for(int count = 0; count < numberss.length ; count++){
    if(count % 2 != 0){
    place = numberss[count];
    }
        odd[count/2] = place;
}
    return odd;

    }

public static int[] taskSix(int[] numberss){
int [] add = new int[numberss.length/2];
int replace = 0;
int sum = 0;

for(int count = 0; count < numberss.length ; count++){
    if(count % 2 == 0){
    replace += numberss[count];
    }
        add[count/2] = replace;
//        for(int counter = 0 ; counter < add.length ; counter++){   
//        }
        
}
    return add;
    }


public static int[] taskSeven(int[] numberss){
int [] oddSum = new int[numberss.length/2];
int sumOfOdd = 0;

for(int count = 0; count < numberss.length ; count++){
    if(count % 2 != 0){
    sumOfOdd += numberss[count];
    }
        oddSum[count/2] = sumOfOdd;
}
    return oddSum;
    }

public static int taskEight(int[] numberss){
int [] even = new int[numberss.length/2];
int replace = 0;
int minimum = numberss[0];
int count = 0;
int counter =  0;
for(count = 0; count < numberss.length ; count++){
    if(count % 2 == 0){
    replace = numberss[count];
    }
        even[count/2] = replace;
}
    if(even[counter++] < minimum){
    minimum = even[count/2];
        }
        return minimum;
    }


public static int taskNine(int[] numberss){
int [] even = new int[numberss.length/2];
int replace = 0;
int maximum = numberss[0];
int count = 0;
int counter =  0;
for(count = 0; count < numberss.length ; count++){
    if(count % 2 == 0){
    even[count/2] = numberss[count];
    }
} 
    for(counter = 0; counter < numberss.length ; counter++){
    if(even[counter++]  > maximum){
    maximum = even[counter];
        }
    }
        return maximum;

    }

public static int[] sort(int[] numberss){
    for(int count = 0; count < numberss.length ; count++){
        for(int counter = 0; counter < numberss.length - 1 ; counter++){
            if(numberss[counter] > numberss[counter + 1]){
                int hold = numberss[counter];
                numberss[counter] = numberss[counter + 1];
                numberss[counter + 1] = hold;
            }
         }
     }
        return numberss;
   }
}
