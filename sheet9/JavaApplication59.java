/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication59;

import java.util.Scanner;

/**
 *
 * @author STUDENT
 */
public class JavaApplication59 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        employee emp = new manger("John Doe", 75000, "IT");

        emp.displayInfo();
        if (emp instanceof manger) {
            manger mgr = (manger) emp;

            System.out.println("Department: " + mgr.getDepartment());
        }
    }
}
    
    
    
    
