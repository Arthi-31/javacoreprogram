package com.tnsif.entity;

public class productdemo {
	public static void main(String[] args) {
		product p1=new product();
		
		p1.setId(1);
		p1.setPname("vivo");
		p1.setPrice(20000);
		
		product p2=new product();
		
		p2.setId(2);
		p2.setPname("apple");
		p2.setPrice(50000);
		
		product p3=new product();
		
		p3.setId(3);
		p3.setPname("oppo");
		p3.setPrice(30000);
		
		System.out.println("First product :");
		System.out.println(p1);
		System.out.println("Second product :");
		System.out.println(p2);
		System.out.println("Third product :");
		System.out.println(p3);
	}
}
