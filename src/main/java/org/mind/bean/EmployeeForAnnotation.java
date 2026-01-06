package org.mind.bean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

// this annotation work as like a spring bean id="classRef"
@Component("emp")
public class EmployeeForAnnotation {

	public EmployeeForAnnotation() {
		System.out.println("i am default constructor...");
	}
	
	private int id;
	private String name;
	private int sal;
	public int getId() {
		return id;
	}
	@Value("1")
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	@Value("Saurabh")
	public void setName(String name) {
		this.name = name;
	}
	public int getSal() {
		return sal;
	}
	@Value("125400")
	public void setSal(int sal) {
		this.sal = sal;
	}
//	-------------------------
/*@PostConstruct this Spring annotatin work like as init-method in <bean> tag same like that 
 * work or call testInit() method directly using annotation  
 * */
	@PostConstruct
	public void testInit() {
		System.out.println("i am Init Method ...");
	}
//	same this call directly testDestroy method 
	@PreDestroy
	public void testDestroy() {
		System.out.println("i am Destroy Method ...");
	}
	
//	utility methods 
	public void show() {
		System.out.println("i am show i.e. utility method ");
	}
}
