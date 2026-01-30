package firedrill_day3;

import java.util.Arrays;

public class ArraysSubtract {
    public static void main(String[] args) {
        int[] number = {3, 4, 5, 6, 7};

        int[] result = evenAdd(number);

        System.out.println(Arrays.toString(result));
    }

    public static int[] evenAdd(int[] number) {
        for (int count = 0; count < number.length; count++) {
            if (number[count] % 2 == 0) {
                number[count] = number[count] + 1;
            } else {
                number[count] = number[count] - 1;
            }
        }
        return number;
    }
}