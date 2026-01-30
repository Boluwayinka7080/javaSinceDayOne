package applications;

import java.util.Scanner;
public class CeasarCipher{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    Ceasar ceasar = new Ceasar();

    
    String menu = """
    1. Encrypt message
    2. Decrypt message
    0. Exit or go back
    """;

    System.out.println(menu);

    System.out.println("What would you like to do,select from option 1-0: ");
    int option = -1;

     while(option != 0){
        System.out.print(menu + "\nEnter option: ");
        option = input.nextInt();

        input.nextLine();

        switch(option){
        case 1:
            System.out.println("Enter the message you want to encrypt: ");
            String alphabet = input.nextLine();

            char[] letters = ceasar.element(alphabet);
            
            System.out.println("Enter how many shifts you want it to count: ");
            int shift = input.nextInt();
            input.nextLine();

            System.out.println(ceasar.encrypt(letters, shift));

            break;


        case 2:
            System.out.println("Enter the message you want to decrypt: ");
            String decryptAlphabet = input.nextLine();

            char[] decryptLetters = ceasar.element(decryptAlphabet);
            
            System.out.println("Enter how many shifts you want it to count: ");
            int decryptShift = input.nextInt();

            System.out.println(ceasar.decrypt(decryptLetters, decryptShift ));


    }
        

   
    
    }

    }

}
