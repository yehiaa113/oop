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
public class employee {
   
    protected String Name;
    protected double Salary;
    public employee(String Name, double Salary) {
        this.Name = Name;
        this.Salary = Salary;
    }

     protected void displayInfo() {
        System.out.println("Name: " + Name + ", Salary: " + Salary);
    }
    }

 