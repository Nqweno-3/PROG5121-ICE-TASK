/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package za.ac.iie.prog6112.prog5121icetask3;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Student
 */
public class MarkCalculatorTest {
    @Test
    public void calculateTotal_withValidMarks_returnCorrectTotal(){
        //Arrange
        //Create an object of the class that we want to test.
        MarkCalculator calculator = new MarkCalculator();
        
        //Act 
        //calls calculateTotal using 40 and 50.
        //This answer returned by the method is stored in actual.
        int actual = calculator.calculateTotal (40,50);
        
        //Arrange 
        //stores the answer that we expect the method produce.
        int expected = 90;
        
        //Assert 
        //compares the expected answer with the actual answer.
        assertEquals(expected,actual);
    
    }
    @Test
    public void calculateAverage_withValidMarks_returnCorrectAverage(){
        //Arrange
        //create an object of the class that we want to test.
        MarkCalculator  calculator = new MarkCalculator();
        
        //Act 
        //calls calculateAverage using 40 and 50.
        //This answer returned by the method is stored in actual.
        double actual = calculator.calculateAverage (40,50);
        
        //Arrange
        //stores the answer that we expect the method produce.
        double expected = 45.0;
        
        //Assert 
        //compares the expected answer with the actual answer.
        //0.001 is the allowed difference between two decimals values.
        assertEquals(expected,actual,0.001);
    }
}
    
    