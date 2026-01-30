package sinceDayOne;

public class Invest{
public static void main(String[] args){ 

    int investmentAmount = 10000;
    int numberOfYear = 10;
    int rate = 5;
    
     int Roi = (rate / 100) * 10000;
        int counter  = investmentAmount + Roi;

        System.out.print("The roi is " + Roi);
        
        System.out.printf( "%s     %s     %s",numberOfYear,rate,investmentAmount);




}





}
