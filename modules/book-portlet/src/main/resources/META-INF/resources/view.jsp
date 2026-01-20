<%@ include file="/init.jsp" %>

	<%@ page import="com.emmanuel.book.service.model.Book" %>
		<%@ page import="java.util.List" %>

			<portlet:defineObjects />

			<portlet:actionURL name="addBook" var="addBookURL" />
			<portlet:actionURL name="updateBook" var="updateBookURL" />
			<portlet:actionURL name="deleteBook" var="deleteBookURL" />

			<% List<Book> books = (List<Book>) renderRequest.getAttribute("books");
					Integer bookCount = (Integer) renderRequest.getAttribute("bookCount");
					if (bookCount == null && books != null) {
					bookCount = books.size();
					}
					%>

					<div class="book-management-portlet">
						<div class="container-fluid-1280">
							<h2>Book Management</h2>

							<% if (bookCount !=null) { %>
								<p><strong>Total books in database: <%= bookCount %></strong></p>
								<% } %>

									<liferay-ui:success key="book-added-successfully" message="book-added-successfully" />
									<liferay-ui:success key="book-updated-successfully" message="book-updated-successfully" />
									<liferay-ui:success key="book-deleted-successfully" message="book-deleted-successfully" />

									<liferay-ui:error key="error-adding-book" message="error-adding-book" />
									<liferay-ui:error key="error-updating-book" message="error-updating-book" />
									<liferay-ui:error key="error-deleting-book" message="error-deleting-book" />

									<c:if test="<%= (Boolean) renderRequest.getAttribute(\" serviceUnavailable\")==Boolean.TRUE %>">
										<div class="alert alert-warning">
											<liferay-ui:message key="error-service-unavailable" />
											<br />
											<small>Please check that the book-service-service bundle is ACTIVE in OSGi Manager.</small>
										</div>
									</c:if>

									<!-- Add Book Form -->
									<aui:form action="<%= addBookURL %>" method="post" name="fm">
										<aui:fieldset label="Add New Book">
											<aui:input name="title" label="Title" required="true" />
											<aui:input name="author" label="Author" required="true" />
											<aui:input name="isbn" label="ISBN" />
											<aui:input name="price" label="Price" type="number" step="0.01" required="true" />
											<aui:button-row>
												<aui:button type="submit" value="Add Book" />
											</aui:button-row>
										</aui:fieldset>
									</aui:form>

									<!-- Books List -->
									<liferay-ui:search-container emptyResultsMessage="No books found."
										total="<%= books != null ? books.size() : 0 %>"
										delta="<%= books != null && books.size() > 0 ? books.size() : 20 %>" deltaParam="delta">
										<liferay-ui:search-container-results
											results="<%= books != null ? books : new java.util.ArrayList<Book>() %>" />

										<liferay-ui:search-container-row className="com.emmanuel.book.service.model.Book" modelVar="book">
											<liferay-ui:search-container-column-text name="ID" property="bookId" />
											<liferay-ui:search-container-column-text name="Title" property="title" />
											<liferay-ui:search-container-column-text name="Author" property="author" />
											<liferay-ui:search-container-column-text name="ISBN" property="isbn" />
											<liferay-ui:search-container-column-text name="Price" property="price" />
											<liferay-ui:search-container-column-jsp name="Actions" path="/book_actions.jsp" />
										</liferay-ui:search-container-row>

										<liferay-ui:search-iterator />
									</liferay-ui:search-container>
						</div>
					</div>