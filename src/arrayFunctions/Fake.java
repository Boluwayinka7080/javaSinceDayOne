package arrayFunctions;

import java.util.Scanner;
public class Fake{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);

        System.out.println("Enter customers name: ");
        String name = input.nextLine();

        String result = name.substring(1);

        System.out.println(result);
    }
}
