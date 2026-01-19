<%@ include file="/init.jsp" %>

<%@ page import="com.emmanuel.object.crud.service.model.Employee" %>
<%@ page import="com.emmanuel.object.crud.service.service.EmployeeLocalServiceUtil" %>
<%@ page import="com.liferay.portal.kernel.util.ParamUtil" %>

<portlet:defineObjects />

<%
long empId = ParamUtil.getLong(renderRequest, "empId");
Employee employee = null;

if (empId > 0) {
	try {
		employee = EmployeeLocalServiceUtil.getEmployee(empId);
	} catch (Exception e) {
		// Employee not found
	}
}
%>

<portlet:renderURL var="viewURL">
	<portlet:param name="mvcPath" value="/view.jsp" />
</portlet:renderURL>

<portlet:actionURL name="updateEmployee" var="updateEmployeeURL" />

<liferay-ui:header
	backURL="<%= viewURL %>"
	title='<%= (employee != null) ? "Edit Employee" : "Add Employee" %>'
/>

<aui:form action="<%= updateEmployeeURL %>" method="post" name="fm">
	<aui:input name="empId" type="hidden" value="<%= (employee != null) ? employee.getEmpId() : 0 %>" />
	
	<aui:fieldset-group markupView="lexicon">
		<aui:fieldset label="Employee Information">
			<aui:input 
				name="empName" 
				label="Name" 
				value="<%= (employee != null) ? employee.getEmpName() : \"\" %>"
				required="true" 
			/>
			<aui:input 
				name="empSalary" 
				label="Salary" 
				type="number"
				value="<%= (employee != null) ? employee.getEmpSalary() : 0 %>"
				required="true" 
			/>
			<aui:input 
				name="empAddress" 
				label="Address" 
				value="<%= (employee != null) ? employee.getEmpAddress() : \"\" %>"
			/>
			<aui:input 
				name="empPhoneNo" 
				label="Phone Number" 
				value="<%= (employee != null) ? employee.getEmpPhoneNo() : \"\" %>"
			/>
		</aui:fieldset>
	</aui:fieldset-group>
	
	<aui:button-row>
		<aui:button type="submit" value="Save" />
		<aui:button type="cancel" value="Cancel" onClick="<%= viewURL %>" />
	</aui:button-row>
</aui:form>
