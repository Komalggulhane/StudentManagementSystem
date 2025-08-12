package com.controller;
	
	import com.entity.Student;
    import com.service.StudentService;
    import com.utils.ScannerUtil;

	public class StudentController {
		
		public static StudentService service = new StudentService();
		
		public static void main(String args[]) {
			
			saveToDB();
			System.out.println();
			getObject();
		}
		
		private static void saveToDB() {
			Student s = new Student();
			service.saveToDB( s );
			
		}

		private static void getObject() {
			System.out.println("Enter Index: ");
			int index = ScannerUtil.scanner.nextInt();
			Student studentDatabase = service.getObject(index);
			
			System.out.println( studentDatabase.getName() );
			System.out.println( studentDatabase.getMarks() );
			System.out.println( studentDatabase.getRollNum() );
		}

		

}
