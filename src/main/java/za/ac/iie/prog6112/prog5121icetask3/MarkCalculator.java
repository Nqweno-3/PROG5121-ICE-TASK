/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.iie.prog6112.prog5121icetask3;

/**
 *
 * @author Student
 */
//This contains a method that calculates the average of two student marks
public class MarkCalculator {
    
    //Calculates the total of two marks
    public int calculateTotal(int markOne, int markTwo){
        int total = markOne + markTwo;
        return total;
    }
    //Calculates the average of two marks
    public double calculateAverage(int markOne, int markTwo){
        double average =(markOne + markTwo)/2.0;
        return average;
            }
            
}
