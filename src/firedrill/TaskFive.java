package firedrill;

public class TaskFive{
    public static void main() {


    int count = 0;
    int counter = count + 4;
    for(counter = 4 ; counter <= 10 ; counter ++)
        if(counter % 4 == 0) {
            if (count == 4)
                System.out.print(counter + " ");
        }
    }
}

