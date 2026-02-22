package com.tap.model;

public class Employee {
	
	private String name;
	private String email;
	private String address;
	private String phonenumber;
	private int age;
	
	public Employee() {
		// TODO Auto-generated constructor stub
	}

	public Employee(String name, String email, String address, String phonenumber, int age) {
		super();
		this.name = name;
		this.email = email;
		this.address = address;
		this.phonenumber = phonenumber;
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhonenumber() {
		return phonenumber;
	}

	public void setPhonenumber(String phonenumber) {
		this.phonenumber = phonenumber;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", email=" + email + ", address=" + address + ", phonenumber=" + phonenumber
				+ ", age=" + age + "]";
	}
	

}
