import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
public class DecimalToBinaryTest{



        @Test
    void testTestingIfTheNumberIsPositive(){
    int actual = DecimalToBinary.decimalToTwo(5);
   
    int expected = 101;
    Assertions.assertEquals(actual,expected);
        }


    @Test
    void testTestingIfUserInputsNegative(){
    int actual = BinaryToDecimal.binaryToDecimal(-5);

    int expected = 5;
    Assertions.assertEquals(actual,expected);


        }


}
    
