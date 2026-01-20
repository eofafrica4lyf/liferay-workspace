<%@ include file="/init.jsp" %>

<%@ page import="com.emmanuel.book.service.model.Book" %>
<%@ page import="com.emmanuel.book.service.service.BookLocalServiceUtil" %>
<%@ page import="com.liferay.portal.kernel.util.ParamUtil" %>

<portlet:defineObjects />

<%
long bookId = ParamUtil.getLong(renderRequest, "bookId");
Book book = null;
boolean isEditMode = false;

if (bookId > 0) {
	try {
		book = BookLocalServiceUtil.getBook(bookId);
		isEditMode = true;
	} catch (Exception e) {
		// Book not found
	}
}
%>

<portlet:renderURL var="viewURL">
	<portlet:param name="mvcPath" value="/view.jsp" />
</portlet:renderURL>

<portlet:actionURL name="<%= isEditMode ? \"updateBook\" : \"addBook\" %>" var="formActionURL" />

<div class="book-management-portlet">
	<div class="container-fluid-1280">
		<liferay-ui:header
			backURL="<%= viewURL %>"
			title='<%= isEditMode ? "Edit Book" : "Add Book" %>'
		/>

		<liferay-ui:success key="book-added-successfully" message="book-added-successfully" />
		<liferay-ui:success key="book-updated-successfully" message="book-updated-successfully" />
		<liferay-ui:error key="error-adding-book" message="error-adding-book" />
		<liferay-ui:error key="error-updating-book" message="error-updating-book" />

		<aui:form action="<%= formActionURL %>" method="post" name="fm">
			<% if (isEditMode) { %>
				<aui:input name="bookId" type="hidden" value="<%= book.getBookId() %>" />
			<% } %>
			
			<aui:fieldset label="Book Information">
				<aui:input 
					name="title" 
					label="Title" 
					value="<%= (book != null) ? book.getTitle() : \"\" %>"
					required="true" 
				/>
				<aui:input 
					name="author" 
					label="Author" 
					value="<%= (book != null) ? book.getAuthor() : \"\" %>"
					required="true" 
				/>
				<aui:input 
					name="isbn" 
					label="ISBN" 
					value="<%= (book != null) ? book.getIsbn() : \"\" %>"
				/>
				<aui:input 
					name="price" 
					label="Price" 
					type="number"
					step="0.01"
					value="<%= (book != null) ? book.getPrice() : 0.0 %>"
					required="true" 
				/>
			</aui:fieldset>
			
			<aui:button-row>
				<aui:button type="submit" value="<%= isEditMode ? \"Save\" : \"Add Book\" %>" />
				<a href="<%= viewURL %>" class="btn btn-secondary" style="padding: 10px 24px; background-color: #6b6c7e; color: white; text-decoration: none; border-radius: 4px; display: inline-block; font-weight: 600; margin-left: 10px; border: none; cursor: pointer;">
					Cancel
				</a>
			</aui:button-row>
		</aui:form>
	</div>
</div>
