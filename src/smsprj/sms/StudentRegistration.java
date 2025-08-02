package smsprj.sms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;



public class StudentRegistration {
	static private HashMap<Integer,Student> sms = new HashMap<Integer, Student>();
	static Scanner sc = new Scanner(System.in);
	void addStudent()
	{
		
		System.out.println("enter student details");
		
		System.out.println("enter student id");
		int id =sc.nextInt();
		
		System.out.println("enter student name");
		String name =sc.next();
		
		System.out.println("enter the usn");
		String usn=sc.next();
		
		System.out.println("enter the sem");
		String sem=sc.next();
		
		System.out.println("enter the email");
		String email=sc.next();
		
		System.out.println("enter student contact");
		long contact =sc.nextLong();
		
		System.out.println("enter student department details");
		System.out.println("department id");
		int deId=sc.nextInt();
		
		System.out.println("enter deparment name");
		String deptName =sc.next();
		Dept dpt = new Dept(id, deptName);
		Student std= new Student(id, name, usn, deId, email, contact, dpt);
		
		if(!sms.containsKey(id))
			sms.put(id, std);
		else
			System.out.println("student Already registered");
	
	}
	void removestudent(int stdId){
		
		if(sms.containsKey(stdId))
		{
			sms.remove(stdId);
		}
		else
			System.out.println("no student by this ID");
		
	}
	
     Student searchStd(int stdId)
     {
    	 return sms.get(stdId);
     }
     void printStd()
     {
    	 System.out.println(sms);
    	 
     }
     
     List<Student> searchByDept(String dept)
     {
    	 List<Student> l = new ArrayList<Student>();
    	 for(Student st:sms.values())
    	 {
    		 if(st.getStdDept().getDeptName().equalsIgnoreCase(dept))
    				 l.add(st);
    	 }
    	 return l;
     }

	public static void main(String[] args) {
	
		StudentRegistration s = new StudentRegistration();
		Scanner in = new Scanner(System.in);
		while(true) 
		{
		 System.out.println("\n1 add student");
		 System.out.println("2 remove student by id");
		 System.out.println("3 search student by id");
		 System.out.println("4 print student");
		 System.out.println("5 Search By dept");
		 System.out.println("6 exit");
		 System.out.println("enter ur choice");
		 int ch = in.nextInt();
		 in.nextLine();
		 switch(ch)
		 {
		 case 1:
		 {
			 s.addStudent();
			 break;
		 }
		 case 2:
		 {
			 System.out.println("enter studenmt id");
			 int id=sc.nextInt();
			 s.removestudent(id);
			 break;
			 
		 }
		 case 3:
		 {
			 System.out.println("enter student id ");
			 int id =sc.nextInt();
			 Student std=s.searchStd(id);
			 if(std!=null)
			 {
				 System.out.println(std);
			 }
			 else
				 System.out.println("no student found");
			 break;
		 }
		 case 4:
		 {
			 s.printStd();
			 break;
			 
		 }
		 case 5:
		 {
			 System.out.println("Enter the dept");
			 String dname=in.nextLine();
			 List<Student> std1=s.searchByDept(dname);
			 for(Student st:std1)
			 {
				 System.out.println(st);
			 }
			 break;
		 }
		 case 6:
		 {
			 System.out.println("do u want to exit");
			 System.exit(0);
			 break;
		 }
		}
		

	}

}
}
