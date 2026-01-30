import java.util.Scanner;
public class LeapYears{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter year of choice: ");
        int year = input.nextInt();
        int numberOfThirtyDays = 120;
        int numberOfThirtyOneDays = 217;
        
        System.out.println("Enter the number of days in february: ");
        int februaryDays = input.nextInt();
        int totalDays = (numberOfThirtyDays + numberOfThirtyOneDays + februaryDays);
        
        if(februaryDays == 28 && totalDays == 365){
        System.out.print(year + " is not A leap year");
        }
        if(februaryDays == 29 && totalDays == 366){
        System.out.print(year + " is  A leap year");
        }
    }

}
