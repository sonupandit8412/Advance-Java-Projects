package com.nt.beans;

public class Student {
      private int sno;
      private String sname;
      private double avg;
      private String course;
	public void setSno(int sno) {
		this.sno = sno;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public void setAvg(double avg) {
		this.avg = avg;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	@Override
	public String toString() {
		return "Student [sno=" + sno + ", sname=" + sname + ", avg=" + avg + ", course=" + course + "]";
	}
      
}
