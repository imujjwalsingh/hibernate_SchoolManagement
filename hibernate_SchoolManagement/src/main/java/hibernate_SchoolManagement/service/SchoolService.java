package hibernate_SchoolManagement.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import hibernate_SchoolManagement.entity.Principal;
import hibernate_SchoolManagement.entity.School;
import hibernate_SchoolManagement.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class SchoolService {
	
	EntityManagerFactory factory = Persistence.createEntityManagerFactory("ujjwal");
	
	EntityManager manager = factory.createEntityManager();
	
	EntityTransaction transaction = manager.getTransaction();
	
	Scanner sc = new Scanner(System.in);
	
	
//	Add School
	
	public void addSchool() {
		
		transaction.begin();
		
		School school = new School();
		
		System.out.println("Enter School ID : ");
		school.setId(sc.nextInt());
		sc.nextLine();
		
		System.out.println("Enter School name : ");
		school.setName(sc.nextLine());
		
		
		Principal principal = new Principal();

        System.out.print("Enter Principal ID: ");
        principal.setId(sc.nextInt());
        sc.nextLine();
        
        System.out.print("Enter Principal Name: ");
        principal.setName(sc.nextLine());

        principal.setSchool(school);
        school.setPrincipal(principal);
        
        
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        List<Student> list = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            Student student = new Student();

            System.out.print("Enter Student " + i + " ID: ");
            student.setId(sc.nextInt());
            sc.nextLine();

            System.out.print("Enter Student " + i + " Name: ");
            student.setName(sc.nextLine());

            student.setSchool(school);
            list.add(student);
        }
        
        school.setStudents(list);

        manager.persist(school);
        transaction.commit();

        System.out.println("School added successfully!");
        
        
        
	}
	
	
//	View School
	
	public void viewSchool() {

	        System.out.print("Enter School ID: ");
	        int id = sc.nextInt();

	        School school = manager.find(School.class, id);

	        if (school != null) {
	            System.out.println("School ID: " + school.getId());
	            System.out.println("School Name: " + school.getName());
	            System.out.println("Principal: " + school.getPrincipal().getName());

	            System.out.println("Students:");
	            for (Student s : school.getStudents()) {
	                System.out.println("* " + s.getName());
	            }
	        } else {
	            System.out.println("School not found!");
	        }
	}
	
	
//	Update School
	
	public void updateSchool() {

        System.out.print("Enter School ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        transaction.begin();

        School school = manager.find(School.class, id);

        if (school != null) {
            System.out.print("Enter new School Name: ");
            school.setName(sc.nextLine());

            transaction.commit();
            System.out.println("School updated successfully!");
        } else {
        
            System.out.println("School not found!");
            
        }
        
    }
	
	
//	Delete School
	
	public void deleteSchool() {

        System.out.print("Enter School ID to delete: ");
        int id = sc.nextInt();

        transaction.begin();

        School school = manager.find(School.class, id);

        if (school != null) {
        	
            manager.remove(school);
            transaction.commit();
            System.out.println("School deleted successfully!");
            
        } else {
            
            System.out.println("School not found!");
            
        }
    }
	
	

}
