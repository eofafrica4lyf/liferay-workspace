<%@ include file="/init.jsp" %>

<%@ page import="com.emmanuel.book.service.model.Book" %>
<%@ page import="com.liferay.portal.kernel.dao.search.ResultRow" %>

<%
// In search-container-column-jsp, get the ResultRow from request
ResultRow row = (ResultRow) request.getAttribute("SEARCH_CONTAINER_RESULT_ROW");
Book book = null;
if (row != null) {
	book = (Book) row.getObject();
}
%>

<% if (book != null) { %>
	<portlet:actionURL name="deleteBook" var="deleteBookURL">
		<portlet:param name="bookId" value="<%= String.valueOf(book.getBookId()) %>" />
	</portlet:actionURL>

	<portlet:renderURL var="editBookURL">
		<portlet:param name="mvcPath" value="/edit_book.jsp" />
		<portlet:param name="bookId" value="<%= String.valueOf(book.getBookId()) %>" />
	</portlet:renderURL>

	<div class="book-actions-buttons" style="display: flex; gap: 8px; justify-content: center;">
		<a href="<%= editBookURL %>" 
			class="btn btn-primary btn-sm" 
			style="padding: 6px 16px; background-color: #0b5fff; color: white; text-decoration: none; border-radius: 4px; display: inline-block; border: 1px solid #0b5fff;">Edit</a>
		<a href="<%= deleteBookURL %>" 
			class="btn btn-danger btn-sm" 
			style="padding: 6px 16px; background-color: #da1414; color: white; text-decoration: none; border-radius: 4px; display: inline-block; border: 1px solid #da1414;"
			onclick="return confirm('Are you sure you want to delete this book?');">Delete</a>
	</div>
<% } %>
