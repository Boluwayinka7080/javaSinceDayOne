package mrChisAssignment;

import java.util.Scanner;
        public class FirstDayChristmas {
            public static void main(String[] args) {
                Scanner input = new Scanner(System.in);

            String songLyrics = """
            CHRISTMAS SONG

            Choose a day:
            1. FIRST DAY
            2. SECOND DAY
            3. THIRD DAY
            4. FOURTH DAY
            5. FIFTH DAY
            6. SIXTH DAY
            7. SEVENTH DAY
            8. EIGHT DAY
            9. NINTH DAY
            10. TENTH DAY
            11. ELEVENTH DAY
            12. TWELFTH DAY
                
            """;
            System.out.println(songLyrics);
            System.out.println("Choose any day from the above (1- 12): ");
            String songOptions = input.next();

                switch (songOptions) {

    case "1": System.out.println("One the First Day of Christmas,\n My true love gave to me,\n And a patridge in a pear tree. "); break;

    case "2": System.out.println("One the Second Day of Christmas, \n My true love gave to me,\n, Two turtle doves, \n And a patridge in a pear tree.");break;

    case "3": System.out.println("On the Third Day of Christmas,\n My true love gave to me,\n Three French Fries,\n Two turtle doves, \n And a patridge in a pear tree.");break;

    case "4": System.out.println("On the Fourth Day of Christmas,\n My true love gave to me,\n Four calling birds,\n Three French Fries,\n Two turtle doves, \n And a patridge in a pear tree.");break;

    case "5": System.out.println("On the Fifth Day of Christmas,\n  My true love gave to me,\n Five golden rings,\n Four calling birds,\n Three French Fries,\n Two turtle doves, \n And a patridge in a pear tree.");break; 
  
    case "6": System.out.println("On the Sixth Day of Christmas,\n  My true love gave to me,\n Six geese a-laying,\n Five golden rings,\n Four calling birds,\n Three French Fries,\n Two turtle doves, \n And a patridge in a pear tree.");break; 

      case "7": System.out.println("On the Seventh Day of Christmas,\n  My true love gave to me,\n Seven swans a-swimming,\n Six geese a-laying,\n Five golden rings,\n Four calling birds,\n Three French Fries,\n Two turtle doves, \n And a patridge in a pear tree.");break; 

      case "8": System.out.println("On the Eight Day of Christmas,\n  My true love gave to me,\n Eight maids a-milking,\n Seven swans a-swimming,\n Six geese a-laying,\n Five golden rings,\n Four calling birds,\n Three French Fries,\n Two turtle doves, \n And a patridge in a pear tree.");break; 

    case "9": System.out.println("On the Ninth Day of Christmas,\n  My true love gave to me,\n Nine ladies dancing,\n Eight maids a-milking,\n Seven swans a-swimming,\n Six geese a-laying,\n Five golden rings,\n Four calling birds,\n Three French Fries,\n Two turtle doves, \n And a patridge in a pear tree.");break; 

    case "10": System.out.println("On the Tenth Day of Christmas,\n  My true love gave to me,\n Ten lords a-leaping,\n Nine ladies dancing,\n Eight maids a-milking,\n Seven swans a-swimming,\n Six geese a-laying,\n Five golden rings,\n Four calling birds,\n Three French Fries,\n Two turtle doves, \n And a patridge in a pear tree.");break; 

    case "11": System.out.println("On the Eleventh Day of Christmas,\n  My true love gave to me,\n Eleven pipers piping,\n Ten lords a-leaping,\n Nine ladies dancing,\n Eight maids a-milking,\n Seven swans a-swimming,\n Six geese a-laying,\n Five golden rings,\n Four calling birds,\n Three French Fries,\n Two turtle doves, \n And a patridge in a pear tree.");break; 

    case "12": System.out.println("On the Twelfth Day of Christmas,\n  My true love gave to me,\n Twelve drummers drumming,\n Eleven pipers piping,\n Ten lords a-leaping,\n Nine ladies dancing,\n Eight maids a-milking,\n Seven swans a-swimming,\n Six geese a-laying,\n Five golden rings,\n Four calling birds,\n Three French Fries,\n Two turtle doves, \n And a patridge in a pear tree.");break; 









                }

            
            }
        }
