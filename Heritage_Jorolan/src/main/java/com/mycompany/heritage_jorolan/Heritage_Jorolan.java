/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.heritage_jorolan;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 *
 * @author PT413
 */
public class Heritage_Jorolan {

    public static void main(String[] args)throws IOException {
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        System.out.print("Enter your Account Name: ");
        String name = br.readLine();
        
        System.out.print("Enter your Account Number: ");
        String number = br.readLine();
        
        System.out.print("Item Pawned: ");
        String item = br.readLine();
        
        System.out.print("Enter Principal Amount: ");
        int prin_amnt = Integer.parseInt(br.readLine());
        
        System.out.print("Enter Terms in months: ");
        int terms = Integer.parseInt(br.readLine());
        
        double I = prin_amnt * (0.03 * terms);
        double H = 0.015;
        double IF = 0.05;
        double Redemp_cost = prin_amnt + I * (0.003 * terms) + (prin_amnt * H) + (prin_amnt * IF);
        
        System.out.println("Name: " + name);
        System.out.println("Number: " + number);
        System.out.println("Item Pawned: " + item);
        System.out.println("Amount: " + prin_amnt);
        System.out.println("Term: " + terms);
        System.out.println("Total Interest Amount: " + I);
        System.out.println("Handling Fee: " + H);
        System.out.println("Interest Fee: " + IF);
        System.out.println("Total Amount to be Paid: " + Redemp_cost);

    }
}
