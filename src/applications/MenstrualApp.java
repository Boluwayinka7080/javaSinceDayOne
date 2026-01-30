package applications;

import java.util.Scanner;
import java.util.Arrays;
import java.util.Calendar;
import java.time.LocalDate;
import java.time.Month;
public class MenstrualApp{
    public static void main(String[] args){

    Scanner input = new Scanner(System.in);
    Calendar calendar = Calendar.getInstance();
    Month month = Month.NOVEMBER;
    LocalDate now = LocalDate.now();

    System.out.println(now);
    System.out.println("---------------------------------------------------------------");
    System.out.print("WELCOME TO TIFE-LP APP ");
    System.out.println("WHERE WOMEN HEALTH IS OUR FIRST PRIORITY");
    System.out.println("----------------------------------------------------------------");

    System.out.print("Enter your name: ");
    String name = input.nextLine();
    String result = name.substring(0,1).toUpperCase() + name.substring(1);

    System.out.println("----------------------------------------------------------------");
    System.out.println("Welcome " + result + " help us personalize your experience on the app");
    System.out.println("----------------------------------------------------------------");

    System.out.println("Do you have any health issue: ");
    String healthIssue = """
    1. PCOS;
    2. Endometriosis;
    3. Stress and anxiety;
    4. Cysts;
    5. Fibriod;
    6. Others;
    7. No;
    """;
    System.out.println(healthIssue);

    System.out.println("Select health condition issue: ");
    String healthConditionOption = input.nextLine();

    switch(healthConditionOption){
    case"6":
    System.out.println("others");
    System.out.println("Enter any other health issue you face: ");
    String otherHealthIssue = input.nextLine();

    System.out.println("How does this affect your period flow every month: ");
    String effect = input.nextLine();

    System.out.println("Any other information you feel we should know?");
    String extraInfo = input.nextLine();
    String result2 = extraInfo.substring(0,1) + extraInfo.substring(1);
    System.out.println(result2);
        }

    System.out.println("What experiences do you face during your period: ");
    String periodExperience = """
    1. Mood Swings;
    2. Vomiting;
    3. Nausea;
    4. Temperature;
    5. Pimple or physical changes
    6. Intense cramps;
    7. Others;
    """;
    System.out.println(periodExperience);

    System.out.println("Enter your periodexperince choice: ");
    String periodExperienceChoice = input.nextLine();

    switch(periodExperienceChoice){
    case"7":
    System.out.println("Enter any other changes or issues yuou face during your period: ");
    String otherHealthExperience = input.nextLine();

    System.out.println("Thanks for sharing your personal experience with us");
    System.out.println("Keep in mind that your informations are fully confidential and they are safe with us");

        }


    int year = calendar.get(Calendar.YEAR);
    System.out.println(year);

    month = Month.of(calendar.get(Calendar.MONTH));
    System.out.print(month);

    System.out.println("Enter the last time you had your period: ");
    int lastFlow = input.nextInt();


//    ===============================

    LocalDate todaysDate = LocalDate.now();
    LocalDate futureDate = todaysDate.plusDays(1);
//    String nextPeriodMonth = LocalDate.p(1);
    System.out.print("Your next period is on the " + lastFlow + "of " + futureDate);

//    ==============================

    System.out.println("What was the last month you had your period: ");
    String lastPeriodMonth = """
            1. JANUARY
            2. FEBRUARY
            3. MARCH
            4. APRIL
            5. MAY
            6. JUNE
            7. JULY
            8. AUGUST
            9. SEPTEMBER
            10. OCTOBER
            11. NOVEMBER
            12. DECEMBER
        """;
   System.out.println(lastPeriodMonth);

   System.out.println("Enter your last period month choice: ");
   String lastPeriodChoice = input.nextLine();
   input.nextLine();

    switch(lastPeriodChoice){
    case"1":
    System.out.println("Your last period was January");
    break;

    case"2":
    System.out.print("Your last period was in the month of February");
    break;

    case"3":
    System.out.print("Your last period was in the month of March");
    break;

    case"4":
    System.out.print("Your last period was in the month of April");
    break;

    case"5":
    System.out.print("Your last period was in the month of May");
    break;

    case"6":
    System.out.print("Your last period was in the month of June");
    break;

   case"7":
    System.out.println("Your last period as July");
    break;

   case"8":
    System.out.print("Your last period was in the month of August");
     break;

   case"9":
    System.out.print("Your last period was in the month of September");
     break;

   case"10":
    System.out.print("Your last period was in the month of October");
     break;

   case"11":
    System.out.print("Your last period was in the month of November");
     break;

   case"12":
    System.out.print("Your last period was in the month of December");
     break;
    }

    System.out.println("Enter how many days your period lasts for: ");
    int periodDays = input.nextInt();

    int endOfPeriod = lastFlow + periodDays;
    System.out.println("Your last period ended " + endOfPeriod + " of the month " + lastPeriodChoice );

    

    System.out.print(month);

//    int day




//    System.out.print("Todays date is " + right);



    }




}
