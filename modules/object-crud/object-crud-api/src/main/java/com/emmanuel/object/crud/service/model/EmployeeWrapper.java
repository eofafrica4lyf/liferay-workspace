/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.emmanuel.object.crud.service.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * This class is a wrapper for {@link Employee}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see Employee
 * @generated
 */
public class EmployeeWrapper
	extends BaseModelWrapper<Employee>
	implements Employee, ModelWrapper<Employee> {

	public EmployeeWrapper(Employee employee) {
		super(employee);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("uuid", getUuid());
		attributes.put("empId", getEmpId());
		attributes.put("empName", getEmpName());
		attributes.put("empSalary", getEmpSalary());
		attributes.put("empAddress", getEmpAddress());
		attributes.put("empPhoneNo", getEmpPhoneNo());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		String uuid = (String)attributes.get("uuid");

		if (uuid != null) {
			setUuid(uuid);
		}

		Long empId = (Long)attributes.get("empId");

		if (empId != null) {
			setEmpId(empId);
		}

		String empName = (String)attributes.get("empName");

		if (empName != null) {
			setEmpName(empName);
		}

		Long empSalary = (Long)attributes.get("empSalary");

		if (empSalary != null) {
			setEmpSalary(empSalary);
		}

		String empAddress = (String)attributes.get("empAddress");

		if (empAddress != null) {
			setEmpAddress(empAddress);
		}

		String empPhoneNo = (String)attributes.get("empPhoneNo");

		if (empPhoneNo != null) {
			setEmpPhoneNo(empPhoneNo);
		}
	}

	@Override
	public Employee cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the emp address of this employee.
	 *
	 * @return the emp address of this employee
	 */
	@Override
	public String getEmpAddress() {
		return model.getEmpAddress();
	}

	/**
	 * Returns the emp ID of this employee.
	 *
	 * @return the emp ID of this employee
	 */
	@Override
	public long getEmpId() {
		return model.getEmpId();
	}

	/**
	 * Returns the emp name of this employee.
	 *
	 * @return the emp name of this employee
	 */
	@Override
	public String getEmpName() {
		return model.getEmpName();
	}

	/**
	 * Returns the emp phone no of this employee.
	 *
	 * @return the emp phone no of this employee
	 */
	@Override
	public String getEmpPhoneNo() {
		return model.getEmpPhoneNo();
	}

	/**
	 * Returns the emp salary of this employee.
	 *
	 * @return the emp salary of this employee
	 */
	@Override
	public long getEmpSalary() {
		return model.getEmpSalary();
	}

	/**
	 * Returns the primary key of this employee.
	 *
	 * @return the primary key of this employee
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the uuid of this employee.
	 *
	 * @return the uuid of this employee
	 */
	@Override
	public String getUuid() {
		return model.getUuid();
	}

	@Override
	public void persist() {
		model.persist();
	}

	/**
	 * Sets the emp address of this employee.
	 *
	 * @param empAddress the emp address of this employee
	 */
	@Override
	public void setEmpAddress(String empAddress) {
		model.setEmpAddress(empAddress);
	}

	/**
	 * Sets the emp ID of this employee.
	 *
	 * @param empId the emp ID of this employee
	 */
	@Override
	public void setEmpId(long empId) {
		model.setEmpId(empId);
	}

	/**
	 * Sets the emp name of this employee.
	 *
	 * @param empName the emp name of this employee
	 */
	@Override
	public void setEmpName(String empName) {
		model.setEmpName(empName);
	}

	/**
	 * Sets the emp phone no of this employee.
	 *
	 * @param empPhoneNo the emp phone no of this employee
	 */
	@Override
	public void setEmpPhoneNo(String empPhoneNo) {
		model.setEmpPhoneNo(empPhoneNo);
	}

	/**
	 * Sets the emp salary of this employee.
	 *
	 * @param empSalary the emp salary of this employee
	 */
	@Override
	public void setEmpSalary(long empSalary) {
		model.setEmpSalary(empSalary);
	}

	/**
	 * Sets the primary key of this employee.
	 *
	 * @param primaryKey the primary key of this employee
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the uuid of this employee.
	 *
	 * @param uuid the uuid of this employee
	 */
	@Override
	public void setUuid(String uuid) {
		model.setUuid(uuid);
	}

	@Override
	public String toXmlString() {
		return model.toXmlString();
	}

	@Override
	protected EmployeeWrapper wrap(Employee employee) {
		return new EmployeeWrapper(employee);
	}

}