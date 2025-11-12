package com.tnsif.contructourexamples;

public class studentdemo {

	public static void main(String[] args) {
		student s1=new student();
		s1.setId(101);
		s1.setName("aruna");
		
		System.out.println(s1);
		
		student s2=new student();
		System.out.println(s2);
		student s3=new student(44,"Arthi");
		System.out.println(s3);
	}

}
