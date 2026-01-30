package applications;

public class Ceasar{
    public char[] element(String word){
        char[] alphabet = word.toCharArray();
         return alphabet;
     }

    public char[] encrypt(char[] alphabet,int shift){
    for(int counter = 0; counter < alphabet.length ; counter++){
    char ch = alphabet[counter];

    if(ch >= 'a' && ch <= 'z'){
    alphabet[counter] = (char) ('a' + (ch- 'a' + shift) % 26);
     }else if(ch >= 'A' && ch <= 'Z'){
    alphabet[counter] = (char) ('A' + (ch - 'A' + shift) % 26);
        }
    }
    return alphabet;
        }


    public char[] decrypt(char[] alphabet,int shift){
    for(int counter = 0; counter < alphabet.length ; counter++){
    char ch = alphabet[counter];

    if(ch >= 'a' && ch <= 'z'){
    alphabet[counter] = (char) ('a' + (ch - 'a' - shift) % 26);
     }else if(ch >= 'A' && ch <= 'Z'){
    alphabet[counter] = (char) ('A' + (ch - 'A' - shift) % 26);
        }
    }
    return alphabet;

            
        }

    }
