/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.apex_jorolan;

import java.io.*;
/**
 *
 * @author PT413
 */
public class Apex_Jorolan {

    public static void main(String[] args)throws IOException {
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        System.out.print("Enter your name: ");
        String name = br.readLine();
        
        System.out.print("Enter your ID Number: ");
        String ID_number = br.readLine();
        
        System.out.print("Number of Days Worked: ");
        int Days_Wrkd = Integer.parseInt(br.readLine());
        
        int Rate = 630;
        int mnthly_pay = Days_Wrkd * Rate;
        int Excess = Days_Wrkd - 26;
        double OT_pay = Excess * (1.5 * Rate);
        double Gross_Pay = mnthly_pay + OT_pay;
        double Total_deduc = 350.00 + 200.00 + (Gross_Pay * 0.03);
        double Net_pay = Gross_Pay - Total_deduc;
        
        System.out.println("Name: " + name);
        System.out.println("ID Number: " + ID_number);
        System.out.println("Monthly Pay: " + mnthly_pay);
        System.out.println("Overtime Pay: " + OT_pay);
        System.out.println("Gross Pay: " + Gross_Pay);
        System.out.println("Tota Deductions: " + Total_deduc);
        System.out.println("Monthly Net Pay: " + Net_pay);
        
    }
}
