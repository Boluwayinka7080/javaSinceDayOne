import java.util.Scanner;
public class Grades{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your grade: ");
        int grade = input.nextInt();

    if(grade >= 90){
    System.out.println("Your grades is A");
    }
    if(grade >= 75 && grade < 90){
    System.out.println("Your grade is B");
    }
    if(grade >= 50 && grade < 75){
    System.out.println("Your grade is C");
    }
    if(grade < 50){
    System.out.println("Your grade is F");
    }
}
}
