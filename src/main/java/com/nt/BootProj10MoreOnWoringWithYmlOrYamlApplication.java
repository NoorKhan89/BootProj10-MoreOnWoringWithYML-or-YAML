package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.sbeans.Employee;

@SpringBootApplication
public class BootProj10MoreOnWoringWithYmlOrYamlApplication {

	public static void main(String[] args) {
		// get IOC COntainer
	   ConfigurableApplicationContext ctx= SpringApplication.run(BootProj10MoreOnWoringWithYmlOrYamlApplication.class, args);
	   // get Spring bean class object
	    Employee emp = ctx.getBean("emp",Employee.class);
	    System.out.println("Employee :-> "+ emp);
	    
	    
	    ctx.close();
	}

}
