package com.shehnaz.Repository;

import com.shehnaz.Model.Employee;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public interface IEmployeeRepo {
    List<Employee> emploeeInfo();

}
