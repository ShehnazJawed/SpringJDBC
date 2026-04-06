package com.shehnaz.SpringJDBC;

import com.shehnaz.Model.Employee;
import com.shehnaz.Repository.EmployeeReoImpl;
import com.shehnaz.Repository.EmployeeRepo2;
import com.shehnaz.Repository.IEmployeeRepo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.Iterator;
import java.util.List;


@SpringBootApplication(scanBasePackages = "com.shehnaz")
public class SpringJdbcApplication {

	public static void main(String[] args) {

		ConfigurableApplicationContext container = SpringApplication.run(SpringJdbcApplication.class, args);
//		IEmployeeRepo repo = container.getBean(IEmployeeRepo.class);
//		repo.emploeeInfo().forEach(e-> System.out.println(e));
		EmployeeReoImpl repo = container.getBean(EmployeeReoImpl.class);
		repo.emploeeInfo().forEach(e-> System.out.println(e));
//		List<Employee> list=repo.emploeeInfo();


//		for(Employee e: list){
//			System.out.println(e);
//		}


//		List<Employee> list=repo.emploeeInfo();
//		Iterator itr=list.iterator();
//		while(itr.hasNext())
//		{
//			System.out.println(itr.next());
//
//		}
		EmployeeRepo2 repo2 = container.getBean(EmployeeRepo2.class);
		Employee emp=new Employee();
		emp.setId(4);
		emp.setName("Hafsa");
		emp.setCity("Karachi");
		repo2.input(emp);
	}

}
