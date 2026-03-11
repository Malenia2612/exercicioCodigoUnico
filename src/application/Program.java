package application;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

import entities.Course;

public class Program {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		Set<Course> course = new HashSet<>();
		 
		System.out.println("How many studants for course A? ");
		
		int numberA = sc.nextInt();
		for (int i = 1; i <= numberA; i++) {
			
			System.out.println("#" + i + " Studant: ");
			int studants = sc.nextInt();
			course.add(new Course(studants));
			
		}
		
		System.out.println("How many studants for course B? ");
		int numberB = sc.nextInt();
		for (int i = 1; i <= numberB; i++) {
			
			System.out.println("#" + i + " Studant: ");
			int studants = sc.nextInt();
			course.add(new Course(studants));
			
		}
		
		System.out.println("How many studants for course C? ");
		int numberC = sc.nextInt();
		for (int i = 1; i <= numberC; i++) {
			
			System.out.println("#" + i + " Studant: ");
			int studants = sc.nextInt();
			course.add(new Course(studants));
			
		}
		
		System.out.println("Total studants: " + course.size());
		
		
		
		
		
		
		
		
		
		
		
		
		
		sc.close();

	}

}
