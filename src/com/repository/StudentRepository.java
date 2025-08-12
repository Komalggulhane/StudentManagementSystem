package com.repository;

import com.entity.Student;
import com.utils.ScannerUtil;

public class StudentRepository {
	
	private static Student[] arr ;
	private static int index = 0;
	
	static {
		System.out.println("Enter the size of Database");
		int size = ScannerUtil.scanner.nextInt();
		arr = new Student[ size ];
	}
	
	public void  saveToDB( Student s ) {
		
		arr [ index++ ] = s;
		System.out.println("Student is Registered!!!!");
	}
	
	public Student getObject(int index) {
		return arr[ index ];
		
	}
	

}
