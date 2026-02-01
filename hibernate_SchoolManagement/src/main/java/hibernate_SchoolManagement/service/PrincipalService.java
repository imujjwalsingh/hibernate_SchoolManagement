package hibernate_SchoolManagement.service;

import java.util.Scanner;

import hibernate_SchoolManagement.entity.Principal;
import hibernate_SchoolManagement.entity.School;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class PrincipalService {
	
EntityManagerFactory factory = Persistence.createEntityManagerFactory("ujjwal");
	
	EntityManager manager = factory.createEntityManager();
	
	EntityTransaction transaction = manager.getTransaction();
	
	Scanner sc = new Scanner(System.in);
	
	
//	Add Principal
	
	public void addPrincipal() {

        transaction.begin();

        Principal principal = new Principal();

        System.out.print("Enter Principal ID: ");
        principal.setId(sc.nextInt());
        sc.nextLine();

        System.out.print("Enter Principal Name: ");
        principal.setName(sc.nextLine());

        System.out.print("Enter School ID to assign Principal: ");
        int schoolId = sc.nextInt();

        School school = manager.find(School.class, schoolId);
        
        if (school != null) {
            principal.setSchool(school);
            school.setPrincipal(principal);

            manager.persist(principal);
            transaction.commit();

            System.out.println("Principal added successfully!");
        } 
        else {
            
            System.out.println("School not found! Principal not added.");
        }
    }
	
	
//	View Principal
	
	public void viewPrincipal() {

        System.out.print("Enter Principal ID: ");
        int id = sc.nextInt();

        Principal principal = manager.find(Principal.class, id);

        if (principal != null) {
            System.out.println("Principal ID: " + principal.getId());
            System.out.println("Principal Name: " + principal.getName());
            System.out.println("School: " + principal.getSchool().getName());
            
        } else {
        	
            System.out.println("Principal not found!");
        }
    }
	
	
//	Update Principal
	
	public void updatePrincipal() {

        System.out.print("Enter Principal ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        transaction.begin();

        Principal principal = manager.find(Principal.class, id);

        if (principal != null) {
            System.out.print("Enter new Principal Name: ");
            principal.setName(sc.nextLine());

            transaction.commit();
            System.out.println("Principal updated successfully!");
            
        } 
        else {
            
            System.out.println("Principal not found!");
        }
    }
	
	
//	Delete Principal
	
	public void deletePrincipal() {

        System.out.print("Enter Principal ID to delete: ");
        int id = sc.nextInt();

        transaction.begin();

        Principal principal = manager.find(Principal.class, id);

        if (principal != null) {

            School school = principal.getSchool();
            if (school != null) {
                school.setPrincipal(null);
            }

            manager.remove(principal);
            transaction.commit();

            System.out.println("Principal deleted successfully!");
            
        }
        else {
            
            System.out.println("Principal not found!");
        }
    }

}
