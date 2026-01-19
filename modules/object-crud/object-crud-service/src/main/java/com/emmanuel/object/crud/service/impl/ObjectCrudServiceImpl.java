/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.emmanuel.object.crud.service.impl;

import com.emmanuel.object.crud.service.model.Employee;
import com.emmanuel.object.crud.service.service.EmployeeLocalService;

import com.liferay.counter.kernel.service.CounterLocalService;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.exception.PortalException;

import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Brian Wing Shun Chan
 */
@Component(
	property = {
		"json.web.service.context.name=objectcrud",
		"json.web.service.context.path=ObjectCrud"
	},
	service = AopService.class
)
public class ObjectCrudServiceImpl implements AopService {
	
	public Employee addEmployee(String empName, long empSalary, String empAddress, String empPhoneNo) {
		
		long empId = _counterLocalService.increment(Employee.class.getName());
		Employee employee = _employeeLocalService.createEmployee(empId);
		employee.setEmpId(empId);
		employee.setEmpName(empName);
		employee.setEmpSalary(empSalary);
		employee.setEmpAddress(empAddress);
		employee.setEmpPhoneNo(empPhoneNo);
		
		Employee employeeInfo = _employeeLocalService.addEmployee(employee);
		return employeeInfo;
	}
	
	public List<Employee> getAllEmployees() {
		return _employeeLocalService.getEmployees(QueryUtil.ALL_POS, QueryUtil.ALL_POS);
	}
	
	public Employee updateEmployee(long empId, String empName, long empSalary, String empPhoneNo, String empAddress) {
		try {
			Employee employee = _employeeLocalService.getEmployee(empId);
			employee.setEmpName(empName);
			employee.setEmpSalary(empSalary);
			employee.setEmpAddress(empAddress);
			employee.setEmpPhoneNo(empPhoneNo);
			_employeeLocalService.updateEmployee(employee);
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
			employee = _employeeLocalService.getEmployee(empId);
			if(employee != null) {
				_employeeLocalService.deleteEmployee(employee);
				return "Employee with ID " + empId + " deleted successfully.";
			}
		} catch (PortalException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return "Employee with ID " + empId + " does not exist.";
	}
	
	@Reference
	private CounterLocalService _counterLocalService;
	
	@Reference
	private EmployeeLocalService _employeeLocalService;
}