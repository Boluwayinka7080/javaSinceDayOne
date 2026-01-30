package mrChisAssignment;

public class Table{
    public static void main(String[] args){
    System.out.printf("%s     %10s     %15s%n","a","b","pow(a,b)");

    for(int index = 1; index <= 5 ; index ++){
        int count = index + 1;
        int pow = (int)Math.pow(index,count);

        System.out.printf("%d    %10d    %15d%n",index,count,pow);
}


}

}
