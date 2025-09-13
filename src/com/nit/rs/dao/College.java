package com.nit.rs.dao;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.nit.rs.pojo.Student;

public class College {
private static final String FILE_NAME="students.csv";
public static void addStudent(Student student) {
try(BufferedWriter bw=new BufferedWriter(new FileWriter("FILE_NAME",true))){
	bw.write(student.toString());
	bw.newLine();
	System.out.println("Student added successfully");
}catch( IOException e) {
	e.printStackTrace();
}
}
public static void viewAllStudent() {
	try(BufferedReader br=new BufferedReader(new FileReader("FILE_NAME"))){
		String line;
		System.out.println("=================================================");
	    System.out.println("sid\nsname\ncourse\nfee");
		System.out.println("=================================================");
		while((line=br.readLine())!=null) {
			String[]values=line.split(",");
			for(String value:values) {
				System.out.println(value+"\t");
			}
			System.out.println();
		}
		System.out.println("==================================================");
	}catch(IOException e) {
		e.printStackTrace();
	}
}
public static void searchStudent(int sid) {
	boolean found= false;
	try(BufferedReader br=new BufferedReader(new FileReader("FILE_NAME"))){
		String line;
		while((line=br.readLine())!=null) {
			String[] data=line.split(",");
			if(Integer.parseInt(data[0])==sid) {
				System.out.println("Student found ->"+line);
				found =true;
				return;
			}
		}
	}catch(IOException e) {
		e.printStackTrace();
	}
	if(!found) {
		System.out.println("Student found");
	}
}
public static void deleteStudent(int sid) {
	StringBuffer sb=new StringBuffer();
	try(BufferedReader br=new BufferedReader(new FileReader("FILE_NAME"))){
		String line;
		boolean deleted=false;
		while((line=br.readLine())!=null) {
			String[] data=line.split(",");
			if(Integer.parseInt(data[0])==sid) {
				deleted=true;
				continue;
			}
			sb.append(line);
			sb.append('\n');
			if(deleted) {
				
			try(BufferedWriter bw=new BufferedWriter(new FileWriter("FILE_NAME"))){
				bw.write(sb.toString());
				bw.flush();
			}catch(IOException e) {
				e.printStackTrace();
			}
			System.out.println("student deleted successfully");
		}else {
			System.out.println("student not found");
		}
	}
}catch(IOException e) {
	e.printStackTrace();

}
}
}