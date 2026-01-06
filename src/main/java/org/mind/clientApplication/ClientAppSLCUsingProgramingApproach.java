package org.mind.clientApplication;

import org.mind.bean.EmployeeForProgrammingApproach;
import org.mind.configuration.TestConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ClientAppSLCUsingProgramingApproach {

	public static void main(String[] args) {

		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(TestConfig.class);
		EmployeeForProgrammingApproach epa = (EmployeeForProgrammingApproach)context.getBean("empPA");
		epa.show();
		context.close();
	}

}
