package com.service;

import com.entity.Student;
import com.repository.StudentRepository;
import com.utils.ScannerUtil;

public class StudentService {
	
	private StudentRepository repository = new StudentRepository();
	


	public void saveToDB(Student s) {
		
		System.out.println("Enter Student Name: ");
		s.setName( ScannerUtil.scanner.next() );
		
		System.out.println("Enter Student Marks: ");
		s.setMarks( ScannerUtil.scanner.nextDouble() );
		
		System.out.println("Enter Student RollNum: ");
		s.setRollNum( ScannerUtil.scanner.nextInt() );
		repository.saveToDB( s);
		
		
	}

	public Student getObject(int index) {
		Student s = repository.getObject(index) ;
		return s;
	}
			

}
