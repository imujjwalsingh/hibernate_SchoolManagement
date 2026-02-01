package hibernate_SchoolManagement.service;

import java.util.Scanner;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import hibernate_SchoolManagement.entity.Student;
import hibernate_SchoolManagement.entity.School;

public class StudentService {

    EntityManagerFactory factory =
            Persistence.createEntityManagerFactory("ujjwal");

    EntityManager manager = factory.createEntityManager();
    EntityTransaction transaction = manager.getTransaction();

    Scanner sc = new Scanner(System.in);

    
//    Add Student
    
    public void addStudent() {

        transaction.begin();

        Student student = new Student();

        System.out.print("Enter Student ID: ");
        student.setId(sc.nextInt());
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        student.setName(sc.nextLine());

        System.out.print("Enter School ID: ");
        int schoolId = sc.nextInt();

        School school = manager.find(School.class, schoolId);

        if (school != null) {
            student.setSchool(school);
            school.getStudents().add(student);

            manager.persist(student);
            transaction.commit();

            System.out.println("Student added successfully!");
            
        }
        else {
            
            System.out.println("School not found! Student not added.");
        }
    }

    
//    View Student
    
    public void viewStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        Student student = manager.find(Student.class, id);

        if (student != null) {
        	
            System.out.println("Student ID: " + student.getId());
            System.out.println("Student Name: " + student.getName());
            System.out.println("School: " + student.getSchool().getName());
            
        } 
        else {
        
        	System.out.println("Student not found!");
        }
    }


//    Update Student
    
    public void updateStudent() {

        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        transaction.begin();

        Student student = manager.find(Student.class, id);

        if (student != null) {
            System.out.print("Enter new Student Name: ");
            student.setName(sc.nextLine());

            transaction.commit();
            System.out.println("Student updated successfully!");
        } 
        else {
           
            System.out.println("Student not found!");
        }
    
    }
    
    
//    Delete Student
    
    public void deleteStudent() {

        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        transaction.begin();

        Student student = manager.find(Student.class, id);

        if (student != null) {
        	
            manager.remove(student);
            transaction.commit();
            System.out.println("Student deleted successfully!");
        } 
        else {
            
            System.out.println("Student not found!");
        }
    }
} 
