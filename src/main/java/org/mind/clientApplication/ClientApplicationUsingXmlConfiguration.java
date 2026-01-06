package org.mind.clientApplication;

import org.mind.bean.Employee;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ClientApplicationUsingXmlConfiguration {
	public static void main(String args[]) {
/*	this is a spring bean life cycle using XML Configuration  when we create an object of 
 * spring container then Test.xml file will be loaded and after calling .getBean() this init
 * and destroy method call automatically 
 * and all utility methods need to call manually 
 */
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("Test.xml");
		Employee e = (Employee)context.getBean("e");
//		this is a utility method need to call manually 
		e.show();
		context.close();
	}
}
