/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fixed2darray;

/**
 *
 * @author PT413
 */
public class FIXED2DARRAY {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[][] table = {
            {1, 2, 3},
            {2, 4, 6},
            {3, 6, 9}
        };
        int total = 0;

        for (int row = 0; row < table.length; row++) {
            for (int col = 0; col < table[row].length; col++) {
                System.out.print(table[row][col] + " ");
                total += table[row][col];
            }
            System.out.println();
        }

        System.out.println("Total: " + total);
    }
    
}
