package com.jsp.custom_id_gen;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.jsp.custom_id_gen.Repo.EmpReo;
import com.jsp.custom_id_gen.entity.Employee;

@SpringBootApplication
public class CustomIdGenApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext run = SpringApplication.run(CustomIdGenApplication.class, args);
		EmpReo bean = run.getBean(EmpReo.class);
		
//		Employee obj=new Employee("yashraj",5000.0);
//		Employee obj1=new Employee("mahesh",60000.0);
		Employee obj2=new Employee("jayesh",60000.0);
		bean.save(obj2);
//		bean.save(obj1);
	}

}
