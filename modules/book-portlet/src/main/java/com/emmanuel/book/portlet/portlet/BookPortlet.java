package com.emmanuel.book.portlet.portlet;

import com.emmanuel.book.portlet.constants.BookPortletKeys;

import com.emmanuel.book.service.model.Book;
import com.emmanuel.book.service.service.BookLocalService;
import com.emmanuel.book.service.service.BookLocalServiceUtil;

import com.liferay.counter.kernel.service.CounterLocalService;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCPortlet;
import com.liferay.portal.kernel.servlet.SessionErrors;
import com.liferay.portal.kernel.servlet.SessionMessages;
import com.liferay.portal.kernel.util.ParamUtil;

import java.io.IOException;
import java.util.List;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import javax.portlet.Portlet;
import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.component.annotations.ReferenceCardinality;
import org.osgi.service.component.annotations.ReferencePolicy;

/**
 * @author user
 */
@Component(
	immediate = true,
	property = {
		"com.liferay.portlet.display-category=category.sample",
		"com.liferay.portlet.header-portlet-css=/css/main.css",
		"com.liferay.portlet.instanceable=true",
		"javax.portlet.display-name=Book Management",
		"javax.portlet.init-param.template-path=/",
		"javax.portlet.init-param.view-template=/view.jsp",
		"javax.portlet.name=" + BookPortletKeys.BOOK,
		"javax.portlet.resource-bundle=content.Language",
		"javax.portlet.security-role-ref=power-user,user"
	},
	service = Portlet.class
)
public class BookPortlet extends MVCPortlet {

	@Override
	public void render(
			RenderRequest renderRequest, RenderResponse renderResponse)
		throws IOException, PortletException {

		String mvcPath = ParamUtil.getString(renderRequest, "mvcPath", "/view.jsp");
		
		if (mvcPath.equals("/view.jsp")) {
			try {
				// Check if service is available
				if (BookLocalServiceUtil.getService() == null) {
					// Service not available - show warning but don't block rendering
					// The JSP will show empty list
					renderRequest.setAttribute("books", new java.util.ArrayList<Book>());
					renderRequest.setAttribute("serviceUnavailable", Boolean.TRUE);
				}
			else {
				List<Book> books = BookLocalServiceUtil.getBooks(
					QueryUtil.ALL_POS, QueryUtil.ALL_POS);
				
				// Debug: Log the count
				int bookCount = BookLocalServiceUtil.getBooksCount();
				System.out.println("DEBUG: Total books in database: " + bookCount);
				System.out.println("DEBUG: Books retrieved: " + (books != null ? books.size() : 0));
				
				renderRequest.setAttribute("books", books);
				renderRequest.setAttribute("bookCount", bookCount);
				renderRequest.setAttribute("serviceUnavailable", Boolean.FALSE);
			}
			}
			catch (Exception e) {
				// Service not available yet, books list will be empty
				renderRequest.setAttribute("books", new java.util.ArrayList<Book>());
				renderRequest.setAttribute("serviceUnavailable", Boolean.TRUE);
				e.printStackTrace();
			}
		}

		super.render(renderRequest, renderResponse);
	}

	public void addBook(
			ActionRequest actionRequest, ActionResponse actionResponse)
		throws IOException, PortletException {

		try {
			if (_counterLocalService == null || BookLocalServiceUtil.getService() == null) {
				SessionErrors.add(actionRequest, "error-service-unavailable");
				return;
			}

			String title = ParamUtil.getString(actionRequest, "title");
			String author = ParamUtil.getString(actionRequest, "author");
			String isbn = ParamUtil.getString(actionRequest, "isbn");
			double price = ParamUtil.getDouble(actionRequest, "price");

			long bookId = _counterLocalService.increment(Book.class.getName());
			
			Book book = BookLocalServiceUtil.createBook(bookId);
			book.setTitle(title);
			book.setAuthor(author);
			book.setIsbn(isbn);
			book.setPrice(price);

			BookLocalServiceUtil.addBook(book);
			
			SessionMessages.add(actionRequest, "book-added-successfully");
		}
		catch (Exception e) {
			SessionErrors.add(actionRequest, "error-adding-book");
			e.printStackTrace();
		}
	}

	public void updateBook(
			ActionRequest actionRequest, ActionResponse actionResponse)
		throws IOException, PortletException {

		try {
			if (BookLocalServiceUtil.getService() == null) {
				SessionErrors.add(actionRequest, "error-service-unavailable");
				return;
			}

			long bookId = ParamUtil.getLong(actionRequest, "bookId");
			String title = ParamUtil.getString(actionRequest, "title");
			String author = ParamUtil.getString(actionRequest, "author");
			String isbn = ParamUtil.getString(actionRequest, "isbn");
			double price = ParamUtil.getDouble(actionRequest, "price");

			Book book = BookLocalServiceUtil.getBook(bookId);

			book.setTitle(title);
			book.setAuthor(author);
			book.setIsbn(isbn);
			book.setPrice(price);

			BookLocalServiceUtil.updateBook(book);
			
			SessionMessages.add(actionRequest, "book-updated-successfully");
		}
		catch (Exception e) {
			SessionErrors.add(actionRequest, "error-updating-book");
			e.printStackTrace();
		}
	}

	public void deleteBook(
			ActionRequest actionRequest, ActionResponse actionResponse)
		throws IOException, PortletException {

		try {
			if (BookLocalServiceUtil.getService() == null) {
				SessionErrors.add(actionRequest, "error-service-unavailable");
				return;
			}

			long bookId = ParamUtil.getLong(actionRequest, "bookId");

			BookLocalServiceUtil.deleteBook(bookId);
			
			SessionMessages.add(actionRequest, "book-deleted-successfully");
		}
		catch (Exception e) {
			SessionErrors.add(actionRequest, "error-deleting-book");
			e.printStackTrace();
		}
	}

	@Reference(
		cardinality = ReferenceCardinality.OPTIONAL,
		policy = ReferencePolicy.DYNAMIC,
		unbind = "-"
	)
	private volatile CounterLocalService _counterLocalService;
}
