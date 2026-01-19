package crud.portlet.portlet;

import crud.portlet.constants.CrudPortletKeys;

import com.emmanuel.object.crud.service.model.Employee;
import com.emmanuel.object.crud.service.service.EmployeeLocalService;

import com.liferay.counter.kernel.service.CounterLocalService;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCPortlet;
import com.liferay.portal.kernel.util.ParamUtil;

import java.util.List;

import java.io.IOException;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import javax.portlet.Portlet;
import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * @author user
 */
@Component(
	property = {
		"com.liferay.portlet.display-category=category.sample",
		"com.liferay.portlet.header-portlet-css=/css/main.css",
		"com.liferay.portlet.instanceable=true",
		"javax.portlet.display-name=Crud",
		"javax.portlet.init-param.template-path=/",
		"javax.portlet.init-param.view-template=/view.jsp",
		"javax.portlet.name=" + CrudPortletKeys.CRUD,
		"javax.portlet.resource-bundle=content.Language",
		"javax.portlet.security-role-ref=power-user,user"
	},
	service = Portlet.class
)
public class CrudPortlet extends MVCPortlet {

	@Override
	public void render(
			RenderRequest renderRequest, RenderResponse renderResponse)
		throws IOException, PortletException {

		// Get all employees and pass to JSP (only for view.jsp)
		String mvcPath = ParamUtil.getString(renderRequest, "mvcPath", "/view.jsp");
		
		if (mvcPath.equals("/view.jsp")) {
			List<Employee> employees = _employeeLocalService.getEmployees(
				QueryUtil.ALL_POS, QueryUtil.ALL_POS);
			
			renderRequest.setAttribute("employees", employees);
		}

		super.render(renderRequest, renderResponse);
	}

	public void addEmployee(
			ActionRequest actionRequest, ActionResponse actionResponse)
		throws PortalException {

		String empName = ParamUtil.getString(actionRequest, "empName");
		long empSalary = ParamUtil.getLong(actionRequest, "empSalary");
		String empAddress = ParamUtil.getString(actionRequest, "empAddress");
		String empPhoneNo = ParamUtil.getString(actionRequest, "empPhoneNo");

		// Generate new employee ID using CounterLocalService
		long empId = _counterLocalService.increment(Employee.class.getName());
		
		Employee employee = _employeeLocalService.createEmployee(empId);
		employee.setEmpName(empName);
		employee.setEmpSalary(empSalary);
		employee.setEmpAddress(empAddress);
		employee.setEmpPhoneNo(empPhoneNo);

		_employeeLocalService.addEmployee(employee);
	}

	public void updateEmployee(
			ActionRequest actionRequest, ActionResponse actionResponse)
		throws PortalException {

		long empId = ParamUtil.getLong(actionRequest, "empId");
		String empName = ParamUtil.getString(actionRequest, "empName");
		long empSalary = ParamUtil.getLong(actionRequest, "empSalary");
		String empAddress = ParamUtil.getString(actionRequest, "empAddress");
		String empPhoneNo = ParamUtil.getString(actionRequest, "empPhoneNo");

		Employee employee = _employeeLocalService.getEmployee(empId);

		employee.setEmpName(empName);
		employee.setEmpSalary(empSalary);
		employee.setEmpAddress(empAddress);
		employee.setEmpPhoneNo(empPhoneNo);

		_employeeLocalService.updateEmployee(employee);
	}

	public void deleteEmployee(
			ActionRequest actionRequest, ActionResponse actionResponse)
		throws PortalException {

		long empId = ParamUtil.getLong(actionRequest, "empId");

		_employeeLocalService.deleteEmployee(empId);
	}

	@Reference
	private CounterLocalService _counterLocalService;
	
	@Reference
	private EmployeeLocalService _employeeLocalService;
}