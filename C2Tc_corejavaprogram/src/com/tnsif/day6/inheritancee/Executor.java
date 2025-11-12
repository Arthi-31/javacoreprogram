package com.tnsif.day6.inheritancee;

public class Executor {

	public static void main(String[] args) {
		Person p = new Person("Arthi",20,"Villupuram");
		System.out.println(p);
		
		Student s = new Student("Aruna",21,"Valavanur",109,"Java");
		System.out.println(s);
		
		Teacher t = new Teacher("keerthi",23,"Villupuram",106,"HOD","am");
		System.out.println(t);

	}

}
