package sinceDayOne;
import java.util.Scanner;
public class Alphabetts{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter any alphabet of choice: ");
        String letter = input.nextLine();

//    String vowel = "a","e","i","o","u";
//

        System.out.print("Enter alphabet: ");
        if( letter.equals("a") || letter.equals("e") || letter.equals("i") || letter.equals("o") || letter.equals("u")){
            System.out.print("A vowel");
        }else{
            System.out.print("A consonant");
        }
//        if else{
//            System.out.print("Invalid input");
//        }
    }

}