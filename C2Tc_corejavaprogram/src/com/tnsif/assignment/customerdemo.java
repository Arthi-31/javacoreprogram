package com.tnsif.assignment;

public class customerdemo {

	public static void main(String[] args) {
		customer c1=new customer();
		c1.setId(43);
		c1.setName("Ramesh");
		c1.setCity("Chennai");
		System.out.println(c1);
		customer c2=new customer();
		System.out.println(c2);
		customer c3=new customer(42,"Suresh","villupuram");
		System.out.println(c3);
		}

}
