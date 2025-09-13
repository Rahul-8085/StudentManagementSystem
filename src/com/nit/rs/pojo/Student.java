package com.nit.rs.pojo;

public class Student {
	private int sid;
	public Student(int sid, String sname, String course, double fee) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.course = course;
		this.fee = fee;
	}
	private String sname;
	private String course;
	private double fee;
	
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

	public double getFee() {
		return fee;
	}

	public void setFee(double fee) {
		this.fee = fee;
	}
	public String toString() {
		return sid+","+sname+","+course+","+fee;
	}
	
	}


