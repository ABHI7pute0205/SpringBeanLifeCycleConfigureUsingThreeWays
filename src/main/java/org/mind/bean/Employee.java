package org.mind.bean;

public class Employee {

	public Employee() {
		System.out.println("I am Default constructor...");
	}
	
	private int id;
	private String name;
	private int sal;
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
	public int getSal() {
		return sal;
	}
	public void setSal(int sal) {
		this.sal = sal;
	}
	
//	------------------------- 
	/*
	 * testInit() , testDestory()  this is are the inbuild methods means this methods call 
	 * automatically when we call getBean("classRef") method  internal method  
	 *
	 * Bean create होऊन properties set झाल्यानंतर ही method automatically call होते.
	 * Resource initialization logic (जे काम object तयार झाल्यावर लगेच करायचं असतं)
	 * Database connection open करणे - File / Socket open करणे - Default values validate करणे
	   Heavy setup logic
	 * 
	 * */
	public void testInit() {
		System.out.println("i am init method...");
	}
	/*Bean container बंद होताना call होते. | Resource cleanup logic (जे resource init मध्ये open केलं ते
	 *बंद करणे  | DB connection close  - File close  - Network connection बंद करणे
	 * */
	public void testDestroy() {
		System.out.println("i am Destroy method...");
	}
//	this is a utility method i.e. custom method this method need to call manually  mhanje user
//	defined valya method 
	public void show() {
		System.out.println("i am show method i.e. utility method ");
	}
}
