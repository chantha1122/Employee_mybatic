package com.example.demo.repository;


import com.example.demo.model.Employee;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface EmployeeRepo {
//   find all
   @Select("""
           SELECT  
               id,
               first_name AS firstname,
               last_name AS lastname,
               email,
               salary,
               department,
               created_at AS createdAt
            FROM employee;
    """)
   List<Employee> findAll();

//   findByid
   @Select("""
    SELECT id,
           first_name AS firstname,
           last_name AS lastname,
           email,
           salary,
           department,
           created_at AS createdAt
    FROM employee
    WHERE id = #{id}
    """)
   Employee findById(long id);

//   add employee
   @Insert("""
    INSERT INTO employee(first_name,last_name,email,salary,department)
    VALUES (#{firstName},#{lastName},#{email},#{salary},#{department})
    """)
   @Options(useGeneratedKeys = true,keyProperty = "id",keyColumn = "id")
   void addEmployee(Employee employee);

//   delete
   @Delete("""
    DELETE FROM employee 
    WHERE id = #{id}
    """
   )
   void deleteEmployeeById(long id);

//   update
   @Update("""
    UPDATE employee
    SET first_name = #{firstName},last_name= #{lastName},email=#{email},salary=#{salary},department=#{department}
    WHERE id = #{id}
    """)
   void updateEmployeeById(Employee employee);
}
