package com.tnsif.inheritance;

public class college {

	private String CollegeName;
	private String Location;
	
	public college(String CollegeName, String Location)
	{
		CollegeName = CollegeName;
		Location = Location;
	}
	public String getCollegeName() {
		return CollegeName;
	}
	public void setCollegeName(String collegeName) {
		CollegeName = collegeName;
	}
	public String getLocation() {
		return Location;
	}
	public void setLocation(String location) {
		Location = location;
	}
	@Override
	public String toString() {
		return "college [CollegeName=" + CollegeName + ", Location=" + Location + "]";
}
}
	
	
