package com.tnsif.contructourexamples;

public class student {
	private int id;
	private String name;
	//Default constructor
	public student()
	{
		this.id=100;
		this.name="Ifet student.";
	}
	public student(int id, String name) {
		this.id=id;
		this.name=name;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}


@Override
public String toString() {
	return "student [id=" + id + ", name=" + name +  "]";
}
}