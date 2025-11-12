package com.tnsif.entity;

public class product {
	private int id;
    private String pname;
    private double price;
	@Override
	public String toString() {
		return "product [id=" + id + ", pname=" + pname + ", price=" + price + "]";
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
		

}
