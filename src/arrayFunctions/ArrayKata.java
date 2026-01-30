package arrayFunctions;

public class ArrayKata{
    public static int ArrayOfIntegers(int[] numbers){
    int largest = numbers[0];
    for(int count = 0; count < numbers.length; count++){
    if(numbers[count] > largest){
    largest = numbers[count];
    }
}
    return largest;
}
    
    public static int ArrayOfIntegers2(int[] numbers){
    int smallest = numbers[0];
    for(int count = 0; count < numbers.length; count++){
    if(numbers[count] < smallest){
    smallest = numbers[count];
    }
}
    return smallest;
}


    public static int sumOfArrayIntegers(int[] numbers){
    int sum = 0;
    for(int count = 0; count < numbers.length ; count++){
    sum += numbers[count];
}
    return sum;
}


    public static int sumOfEvenArrayIntegers(int[] numbers){
    int sum = 0;
    for(int count = 0; count < numbers.length ; count++){
    if(numbers[count] % 2 == 0){
    sum += numbers[count];
}
    }
    return sum;
}

    public static int sumOfOddArrayIntegers(int[] numbers){
    int sum = 0;
    for(int count = 0; count < numbers.length ; count++){
    if(numbers[count] % 2 != 0){
    sum += numbers[count];
    }
}
    return sum;

}


    public static int noOfOddNumbers(int[] numbers){
    int counter = 0;
    for(int count = 0; count < numbers.length ; count++){
    if(numbers[count] % 2 == 0){
    counter++;
    }
}
    return counter;
}

    public static int noOfEvenNumbers(int[] numbers){
    int counter = 0;
    for(int count = 0; count < numbers.length ; count++){
    if(numbers[count] % 2 != 0){
    counter++;
    }
}
    return counter;
}
    
    public static int range(int[] numbers){
    int largest = numbers[0];
    int smallest = numbers[0];
    for(int count = 0; count < numbers.length; count++){
    if(numbers[count] > largest){
    largest = numbers[count];
    }
}
    for(int count = 0; count < numbers.length; count++){
    if (numbers[count] < smallest){
    smallest = numbers[count];
    }
}
    return largest;
}


    public static int evenNumbers(int[] numbers){
    int number = numbers[0];
    for(int count = 0;count < numbers.length ; count++){
    if(numbers[count] % 2 == 0){
    number = numbers[count];
}    
    }
    return number;
}

    public static int oddNumbers(int[] numbers){
    int number = numbers[0];
    for(int count = 0;count < numbers.length ; count++){
    if(numbers[count] % 2 != 0){
    number = numbers[count];
}    
    }
    return number;
}

    public static int [] squareNumber(int[] numbers){
        int [] square = new int [numbers.length];
    for(int count = 0; count < numbers.length ; count++){
     square[count] = square[count] * square[count];
    }
    return square;
}
    
}
