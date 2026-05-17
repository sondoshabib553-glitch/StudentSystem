/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package assignment2;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author ayman
 */
public class Assignment2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException  {
          ArrayList<Student> students = new ArrayList<>();
        Scanner input = new Scanner(System.in);

        try {
            System.out.println("Enter first student data:");

            System.out.print("ID: ");
            int id1 = input.nextInt();
            input.nextLine();

            System.out.print("Name: ");
            String name1 = input.nextLine();

            System.out.print("GPA: ");
            float gpa1 = input.nextFloat();

            System.out.print("Level: ");
            int level1 = input.nextInt();
            input.nextLine();

            Student s1 = new Student(id1, name1, gpa1, level1);
            students.add(s1);
 
            System.out.println("\nEnter second student data:");

            System.out.print("ID: ");
            int id2 = input.nextInt();
            input.nextLine();

            System.out.print("Name: ");
            String name2 = input.nextLine();

            System.out.print("GPA: ");
            float gpa2 = input.nextFloat();

            System.out.print("Level: ");
            int level2 = input.nextInt();
            input.nextLine();

            Student s2 = new Student(id2, name2, gpa2, level2);
            students.add(s2);


           
            System.out.println("\nEnter third student data:");

            System.out.print("ID: ");
            int id3 = input.nextInt();
            input.nextLine();

            System.out.print("Name: ");
            String name3 = input.nextLine();

            System.out.print("GPA: ");
            float gpa3 = input.nextFloat();

            System.out.print("Level: ");
            int level3 = input.nextInt();
            input.nextLine();

            Student s3 = new Student(id3, name3, gpa3, level3);
            students.add(s3);

 
            System.out.println("\nEnter fourth student data:");

            System.out.print("ID: ");
            int id4 = input.nextInt();
            input.nextLine();

            System.out.print("Name: ");
            String name4 = input.nextLine();

            System.out.print("GPA: ");
            float gpa4 = input.nextFloat();

            System.out.print("Level: ");
            int level4 = input.nextInt();
            input.nextLine();

            Student s4 = new Student(id4, name4, gpa4, level4);
            students.add(s4);

 
            System.out.println("\nEnter fifth student data:");

            System.out.print("ID: ");
            int id5 = input.nextInt();
            input.nextLine();

            System.out.print("Name: ");
            String name5 = input.nextLine();

            System.out.print("GPA: ");
            float gpa5 = input.nextFloat();

            System.out.print("Level: ");
            int level5 = input.nextInt();
            input.nextLine();

            Student s5 = new Student(id5, name5, gpa5, level5);
            students.add(s5);

 
            ObjectOutputStream out = new ObjectOutputStream(  new FileOutputStream("students.dat" ));
            out.writeObject(students);

            out.close();
            System.out.println("\nData saved successfully!");

            ObjectInputStream in = new ObjectInputStream(new FileInputStream("students.dat"));
          
            ArrayList<Student> readStudents =  (ArrayList<Student>) in.readObject() ;
            in.close();
            
            System.out.println("\nStudents Data:");
            for (Student s : readStudents) {
                System.out.println("ID: " + s.getId());
                System.out.println("Name: " + s.getName());
                System.out.println("GPA: " + s.getGpa());
                System.out.println("Level: " + s.getLevel());

                System.out.println("----------------");
            }
           

        } catch (Exception  d) {

            System.out.println("Error: " + d.getMessage());
        }

        input.close();
    }
}