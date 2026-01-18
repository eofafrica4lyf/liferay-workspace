create table EMPLOYEE_Employee (
	uuid_ VARCHAR(75) null,
	empId LONG not null primary key,
	empName VARCHAR(75) null,
	empSalary LONG,
	empAddress VARCHAR(75) null,
	empPhoneNo VARCHAR(75) null
);