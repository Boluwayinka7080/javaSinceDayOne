package sinceDayOne;

public class IndexReturn {
    public static void main(String[] args) {
        int[] numbers = {2, 3, 4, 5};
        System.out.print(input(numbers));

    }

    public static int input(int[] numbers) {
//    numbers = {2,3,4,5};

//    System.out.println(Arrays.toString(combineArray(numbers)));
// 

    int index = 0;

        for (int count = 0; count < numbers.length; count++) {
            index += numbers[count];
//    if (int count == numbers.length - 1);
//

        }
        return index;
    }
}



