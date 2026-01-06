package org.mind.bean;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component("empPA")
public class EmployeeForProgrammingApproach implements InitializingBean, DisposableBean{
/*
 * we have interfaces to see how spring bean life cycle work i.e. programing approach 
 * InitializingBean -> this interface contain init method i.e. afterPropertiesSet method we 
 * override this method and archieve same goal using this method like as inti method executes 
 * tasks after obejct created immediately 
 * 
 * DisposableBean -> this iterface is to provide destroy method we override it and write a logic
 * inti which is execute before the container close i.e. resource clean up logic and file close 
 * DB close etc. 
 * */
	public EmployeeForProgrammingApproach() {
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
	
	public void afterPropertiesSet() {
		System.out.println("i am Init Method ...");
	}
	
	public void destroy()throws Exception {
		System.out.println("i am Destroy Method ...");
	}
	
//	utility methods 
	public void show() {
		System.out.println("i am show i.e. utility method ");
	}
}
