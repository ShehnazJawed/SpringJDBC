package com.shehnaz.Repository;

import com.shehnaz.Model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeRepo2 implements IEmployeeRepo{

    @Autowired
    private JdbcTemplate jdbcTemplate;

//    private String sql="INSERT INTO EMPLOEE(id,name,city) VALUES(4,AHmed,Karachi)";
      private String sql="INSERT INTO EMPLOEE(id,name,city) VALUES(?,?,?)";
    public void input(Employee emp)
    {
        jdbcTemplate.update(sql,emp.getId(),emp.getName(),emp.getCity());
    }
    @Override
    public List<Employee> emploeeInfo() {
        return List.of();
    }
}
