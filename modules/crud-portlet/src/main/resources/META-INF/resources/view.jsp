<%@ include file="/init.jsp" %>

<%@ page import="com.emmanuel.object.crud.service.model.Employee" %>
<%@ page import="java.util.List" %>

<portlet:defineObjects />

<portlet:actionURL name="addEmployee" var="addEmployeeURL" />
<portlet:actionURL name="updateEmployee" var="updateEmployeeURL" />
<portlet:actionURL name="deleteEmployee" var="deleteEmployeeURL" />

<%
List<Employee> employees = (List<Employee>) renderRequest.getAttribute("employees");
%>

<div class="container-fluid-1280">
	<h2>Employee Management</h2>
	
	<!-- Add Employee Form -->
	<aui:form action="<%= addEmployeeURL %>" method="post" name="fm">
		<aui:fieldset-group markupView="lexicon">
			<aui:fieldset label="Add New Employee">
				<aui:input name="empName" label="Name" required="true" />
				<aui:input name="empSalary" label="Salary" type="number" required="true" />
				<aui:input name="empAddress" label="Address" />
				<aui:input name="empPhoneNo" label="Phone Number" />
				<aui:button-row>
					<aui:button type="submit" value="Add Employee" />
				</aui:button-row>
			</aui:fieldset>
		</aui:fieldset-group>
	</aui:form>
	
	<!-- Employees List -->
	<liferay-ui:search-container
		emptyResultsMessage="No employees found."
		total="<%= employees != null ? employees.size() : 0 %>"
	>
		<liferay-ui:search-container-results
			results="<%= employees %>"
		/>
		
		<liferay-ui:search-container-row
			className="com.emmanuel.object.crud.service.model.Employee"
			modelVar="employee"
		>
			<liferay-ui:search-container-column-text
				name="ID"
				property="empId"
			/>
			<liferay-ui:search-container-column-text
				name="Name"
				property="empName"
			/>
			<liferay-ui:search-container-column-text
				name="Salary"
				property="empSalary"
			/>
			<liferay-ui:search-container-column-text
				name="Address"
				property="empAddress"
			/>
			<liferay-ui:search-container-column-text
				name="Phone"
				property="empPhoneNo"
			/>
			<liferay-ui:search-container-column-jsp
				name="Actions"
				path="/employee_actions.jsp"
			/>
		</liferay-ui:search-container-row>
		
		<liferay-ui:search-iterator />
	</liferay-ui:search-container>
</div>