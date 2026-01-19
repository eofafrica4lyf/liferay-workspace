/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.emmanuel.object.crud.service.model.impl;

import com.emmanuel.object.crud.service.model.Employee;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

/**
 * The cache model class for representing Employee in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class EmployeeCacheModel
	implements CacheModel<Employee>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof EmployeeCacheModel)) {
			return false;
		}

		EmployeeCacheModel employeeCacheModel = (EmployeeCacheModel)object;

		if (empId == employeeCacheModel.empId) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, empId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(13);

		sb.append("{uuid=");
		sb.append(uuid);
		sb.append(", empId=");
		sb.append(empId);
		sb.append(", empName=");
		sb.append(empName);
		sb.append(", empSalary=");
		sb.append(empSalary);
		sb.append(", empAddress=");
		sb.append(empAddress);
		sb.append(", empPhoneNo=");
		sb.append(empPhoneNo);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public Employee toEntityModel() {
		EmployeeImpl employeeImpl = new EmployeeImpl();

		if (uuid == null) {
			employeeImpl.setUuid("");
		}
		else {
			employeeImpl.setUuid(uuid);
		}

		employeeImpl.setEmpId(empId);

		if (empName == null) {
			employeeImpl.setEmpName("");
		}
		else {
			employeeImpl.setEmpName(empName);
		}

		employeeImpl.setEmpSalary(empSalary);

		if (empAddress == null) {
			employeeImpl.setEmpAddress("");
		}
		else {
			employeeImpl.setEmpAddress(empAddress);
		}

		if (empPhoneNo == null) {
			employeeImpl.setEmpPhoneNo("");
		}
		else {
			employeeImpl.setEmpPhoneNo(empPhoneNo);
		}

		employeeImpl.resetOriginalValues();

		return employeeImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		uuid = objectInput.readUTF();

		empId = objectInput.readLong();
		empName = objectInput.readUTF();

		empSalary = objectInput.readLong();
		empAddress = objectInput.readUTF();
		empPhoneNo = objectInput.readUTF();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		if (uuid == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(uuid);
		}

		objectOutput.writeLong(empId);

		if (empName == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(empName);
		}

		objectOutput.writeLong(empSalary);

		if (empAddress == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(empAddress);
		}

		if (empPhoneNo == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(empPhoneNo);
		}
	}

	public String uuid;
	public long empId;
	public String empName;
	public long empSalary;
	public String empAddress;
	public String empPhoneNo;

}