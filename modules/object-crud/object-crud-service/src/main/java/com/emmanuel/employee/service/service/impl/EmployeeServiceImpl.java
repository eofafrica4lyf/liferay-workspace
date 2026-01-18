/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.emmanuel.employee.service.service.impl;

import com.emmanuel.employee.service.service.base.EmployeeServiceBaseImpl;

import com.liferay.portal.aop.AopService;

import org.osgi.service.component.annotations.Component;

/**
 * @author Brian Wing Shun Chan
 */
@Component(
	property = {
		"json.web.service.context.name=employee",
		"json.web.service.context.path=Employee"
	},
	service = AopService.class
)
//public class EmployeeServiceImpl extends EmployeeServiceBaseImpl {
public class EmployeeServiceImpl extends EmployeeServiceBaseImpl {
		public Employee addEmployee(String empName, long empSalary, String empAddress, String empPhoneNo) {
			
			long empId = counterLocalService.increment(Employee.class.getName());
			Employee employee = employeeLocalService.createEmployee(empId);
			employee.setEmpId(empId);
			employee.setEmpName(empName);
			employee.setEmpSalary(empSalary);
			employee.setEmpAddress(empAddress);
			employee.setEmpPhoneNo(empPhoneNo);
			
			Employee employeeInfo = employeeLocalService.addEmployee(employee);
			return employeeInfo;
		}
		
		public List<Employee> getAllEmployees() {
			return employeeLocalService.getEmployees(QueryUtil.ALL_POS, QueryUtil.ALL_POS);
		}
		
		public Employee updateEmployee(long empId, String empName, long empSalary, String empPhoneNo, String empAddress) {
			try {
				Employee employee = employeeLocalService.getEmployee(empId);
				employee.setEmpName(empName);
				employee.setEmpSalary(empSalary);
				employee.setEmpAddress(empAddress);
				employee.setEmpPhoneNo(empPhoneNo);
				employeeLocalService.updateEmployee(employee);
				return employee;
			} catch (PortalException e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			return null;
		}
		
		public String deleteEmployeeById(long empId) {
			Employee employee;
			try {
				employee = employeeLocalService.getEmployee(empId);
				if(employee != null) {
					employeeLocalService.deleteEmployee(employee);
					return "Employee with ID" + empId + " deleted successfully.";
				}
			} catch (PortalException e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			return "Employee with ID" + empId + " does not exist.";
		}
}
//}