package com.tnsif.entity;

public class studentdemo {

	public static void main(String[] args) {
		student s1=new student();
		
		s1.setRollNo(1);
		s1.setName("Arthi");
        s1.setDepartment("ECE");
        
        student s2=new student();
        
        s2.setRollNo(2);
        s2.setName("Aruna");
        s2.setDepartment("ECE");
        
        student s3=new student();
        
        s3.setRollNo(3);
        s3.setName("Keerthi");
        s3.setDepartment("ECE");
        
        System.out.println("First student :");
        System.out.println(s1);
        System.out.println("Second student :");
        System.out.println(s2);
        System.out.println("Third student :");
        System.out.println(s3);
	}

}
