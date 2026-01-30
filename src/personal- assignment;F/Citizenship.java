import java.util.Scanner;
public class Citizenship{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your age: ");
        int age = input.nextInt();
        
        if(age < 13){
        System.out.print("A child");
        }

        if(age >= 13 && age <= 19){
        System.out.print("You are a teenager");
        }

        if(age > 19 && age < 60){
        System.out.print("You are an adult");
        }

        if(age > 60){
        System.out.print("You are a senior citizen");
        }
}
}
