package com.model;

public class Student {

	private int sno;
	private String name;
	private String userName;
	private String email;
	private String mobile;
	private int age;

	public int getSno() {
		return sno;
	}

	public void setSno(int sno) {
		this.sno = sno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public Student(int sno, String name, String userName, String email, String mobile, int age) {
		super();
		this.sno = sno;
		this.name = name;
		this.userName = userName;
		this.email = email;
		this.mobile = mobile;
		this.age = age;
	}

	public Student() {

	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", userName=" + userName + ", email=" + email + ", mobile=" + mobile + ", age="
				+ age + "]";
	}
}
