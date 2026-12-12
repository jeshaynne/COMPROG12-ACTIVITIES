/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fixed1darray;

/**
 *
 * @author PT413
 */
public class FIXED1DARRAY {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        int[] numbers = {5, 10, 15, 20, 25};
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Student " + (i + 1) + ": " + numbers[i]);
            sum += numbers[i];
        }

        System.out.println("Total money collected: " + sum);
    }
    
}
