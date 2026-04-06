package com.shehnaz.Repository;

import com.shehnaz.Model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class EmployeeReoImpl implements IEmployeeRepo
{
    private static final String SQL_QUERY = "SELECT * FROM EMPLOEE" ;
    private ArrayList<Employee> list;
     Connection connection=null;
    @Autowired
    private DataSource dataSource;



    @Override
    public List<Employee> emploeeInfo()  {
        try
        {
            System.out.println("Implementation of datasource"+dataSource.getClass().getName());
            connection=dataSource.getConnection();
            PreparedStatement pstmt=connection.prepareStatement(SQL_QUERY);
            ResultSet rs = pstmt.executeQuery();
            list = new ArrayList<>();
            while(rs.next())
            {
                Employee emp=new Employee();
                emp.setId(rs.getInt(1));
                emp.setCity(rs.getNString(2));
                emp.setName(rs.getNString(3));
                list.add(emp);
            }


        }
        catch (Exception e)
        {
            e.printStackTrace();

        }
        finally {
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        return list;
    }
}
