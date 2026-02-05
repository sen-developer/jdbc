package org.spring.service;

import org.spring.dao.EmployeeDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeReportService {

    private EmployeeDao employeeDao;

    @Autowired
    public void setEmployeeDao(EmployeeDao employeeDao) {
        this.employeeDao = employeeDao;
    }

    public void printReport() {
        System.out.println("Employee Report Start");

        System.out.println("Employee Count = " + employeeDao.getEmployeesCount());
        System.out.println("First Hired Employee Count = " + employeeDao.findFirstHiredEmployee());
        System.out.println("Highest Salary Employee Count = " + employeeDao.findEmployeeWithHighestSalary());

        System.out.println("Employees List");
        employeeDao.findEmployees()
                .forEach(System.out::println);

        System.out.println("Employee Report Stop");
    }
}
