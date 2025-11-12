package com.tnsif.day6.staticc;

public class StaticDemo {
	{
		System.out.println("instance block");
	}
	//static block
	static {
		System.out.println("Welcome to Static Block");
	}
	public static void main(String[] args) {
		StaticDemo s=new StaticDemo();
		StaticDemo s1= new StaticDemo();
		System.out.println("Main Block");

	}

}
