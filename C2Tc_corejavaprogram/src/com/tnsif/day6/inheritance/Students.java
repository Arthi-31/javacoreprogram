package com.tnsif.day6.inheritance;

public class Students extends College {

	private int sid;
	private String sname;
	private String course;
	
	public Students(String CollegeName, String Location, int sid, String sname, String course) {
		super(CollegeName, Location);
		this.sid = sid;
		this.sname = sname;
		this.course = course;
	}
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	@Override
	public String toString() {
		return "Students [sid=" + sid + ", sname=" + sname + ", course=" + course + ", getCollegeName()="
				+ getCollegeName() + ", getLocation()=" + super.getLocation() + "]";
	}
}
