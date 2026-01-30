import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
public class BinaryToDecimalTest{



        @Test
    void testTestingIfTheNumberIsPositive(){
    int actual = BinaryToDecimal.binaryToDecimal(101);
   
    int expected = 5;
    Assertions.assertEquals(actual,expected);
        }


    @Test
    void testTestingIfUserInputsNegative(){
    int actual = BinaryToDecimal.binaryToDecimal(-101);

    int expected = 5;
    Assertions.assertEquals(actual,expected);


        }


}
    

