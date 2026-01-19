<%@ include file="/init.jsp" %>

<%@ page import="com.emmanuel.object.crud.service.model.Employee" %>

<%
Employee employee = (Employee) row.getObject();
%>

<portlet:actionURL name="deleteEmployee" var="deleteEmployeeURL">
	<portlet:param name="empId" value="<%= String.valueOf(employee.getEmpId()) %>" />
</portlet:actionURL>

<portlet:renderURL var="editEmployeeURL">
	<portlet:param name="mvcPath" value="/edit_employee.jsp" />
	<portlet:param name="empId" value="<%= String.valueOf(employee.getEmpId()) %>" />
</portlet:renderURL>

<liferay-ui:icon-menu
	direction="left-side"
	icon="<%= \"\" %>"
	markupView="lexicon"
	message="<%= \"\" %>"
	showWhenSingleIcon="<%= true %>"
>
	<liferay-ui:icon
		message="Edit"
		url="<%= editEmployeeURL %>"
	/>
	
	<liferay-ui:icon-delete
		url="<%= deleteEmployeeURL %>"
	/>
</liferay-ui:icon-menu>
