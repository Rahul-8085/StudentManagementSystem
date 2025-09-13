package com.nit.rs.main;

import java.util.Scanner;

import com.nit.rs.dao.College;
import com.nit.rs.pojo.Student;

public class frontOffice {

	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		while(true) {
			System.out.println("\n==========Student Management System==========");
			System.out.println("1. Add Student");
			System.out.println("2. View All Student");
			System.out.println("3. Search Student");
			System.out.println("4. Delete Student");
			System.out.println("5. Exit");
			System.out.println("Choose an option: ");
			int choice=scn.nextInt();scn.nextLine();
			
			switch(choice){
			case 1:{
				System.out.println("Enter SID: ");
				int sid=scn.nextInt();scn.nextLine();
				System.out.println("Enter Sname: ");
				String sname=scn.nextLine();
				System.out.println("Enter Course: ");
				String course=scn.nextLine();
				System.out.println("Enter Fee: ");
				double fee=scn.nextInt();scn.nextLine();
				Student student=new Student(sid,sname,course,fee);
				College.addStudent(student);
				break;
			}
			case 2:{
				College.viewAllStudent();
				break;
			}
			case 3:{
				System.out.println("Enter Student ID to Search Student:");
				int sid=scn.nextInt();
				College.searchStudent(sid);
				break;
			}
			case 4:{
				System.out.println("Enter Student ID to delete:");
				int sid=scn.nextInt();
				College.deleteStudent(sid);
				break;
			}
			case 5:{
				System.out.println("Exiting_____________GoodBye!");
				scn.close();
				System.exit(0);
				break;
			}
			default:
				System.out.println("Invalid choice! Try again.");
		  }
	   }
	}

}
