package controlStatements;

public class Sales{
    public static void main(String[] args){
        int wagesOfWorkers = 200;
        double standardRate = 0.9;
        double valueOfItem1 = 239.99;
        double wagesAtSalesEnd1 = wagesOfWorkers + (standardRate * valueOfItem1);
        System.out.println("The wage for item1 is " + wagesAtSalesEnd1 );

        double valueOfItem2 = 129.75;
        double wagesAtSalesEnd2 = wagesOfWorkers + (standardRate * valueOfItem2);
        System.out.println("The wage for item2 is " + wagesAtSalesEnd2 );


        double valueOfItem3 = 99.95;
        double wagesAtSalesEnd3 = wagesOfWorkers + (standardRate * valueOfItem3);
        System.out.println("The wage for item3 is " + wagesAtSalesEnd3 );


        double valueOfItem4 = 350.89;
        double wagesAtSalesEnd4 = wagesOfWorkers + (standardRate * valueOfItem4);
        System.out.println("The wage for item4 is " + wagesAtSalesEnd4 );


    }

}
