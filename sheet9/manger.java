/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication59;

/**
 *
 * @author STUDENT
 */
public class manger extends employee {
         private String department;
         
         public manger(String name,double Salary,String department ) {
                 super(name, Salary);
                 this .department=department;
         }
         @Override
         public void displayInfo(){
         super.displayInfo();
                 System.out.println("Department: " + department );

}
         public String getDepartment(){
         return department;
         }
         
 }
   
   

