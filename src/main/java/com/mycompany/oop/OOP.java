/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.oop;

/**
 *
 * @author sheila
 */
import java.util.Scanner;
public class OOP {

    public static void main(String[] args) {
        
        Scanner s = new Scanner(System.in);
          
        System.out.print("FirstName : ");
        String firstName = s.nextLine();
        
        System.out.print("LastName : ");
        String lastName = s.nextLine();
        
        System.out.print("Course : ");
        String course = s.nextLine();
        
        System.out.print("Age : ");
        int age = s.nextInt();
        
        System.out.print("Sex : ");
        char sex = s.next().charAt(0);
        
        
        
        Student s1 = new Student(firstName, lastName, course, age, sex);
        

       

    }
}
