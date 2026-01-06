package org.mind.clientApplication;

import org.mind.bean.EmployeeForAnnotation;
import org.mind.configuration.TestConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ClientApplicationUsingSpringAnnotation {

	public static void main(String[] args) {

/*he je container aahe te annotation sobat work kar t and yat TestConfig.class file pass 
  kara y che same like as a .xml sarkh TestConfit madhl @Configuration annotation scan kele 
  class cha object pass kar t or decide kar t kon ti bean call kara y che ye  te 
*/	
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(TestConfig.class);
		
		EmployeeForAnnotation ea = (EmployeeForAnnotation)context.getBean("emp");
		ea.show();
		context.close();
	}

}
