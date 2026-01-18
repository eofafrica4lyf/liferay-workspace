package com.sayhello.portlet;

import com.sayhello.constants.SayHelloPortletKeys;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCPortlet;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.WebKeys;

import javax.portlet.Portlet;

import java.io.IOException;

import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import org.osgi.service.component.annotations.Component;

/**
 * @author user
 */
@Component(
	property = {
		"com.liferay.portlet.display-category=category.sample",
		"com.liferay.portlet.header-portlet-css=/css/main.css",
		"com.liferay.portlet.instanceable=true",
		"javax.portlet.display-name=Object Entry Editor (SayHello)",
		"javax.portlet.init-param.template-path=/",
		"javax.portlet.init-param.view-template=/view.jsp",
		"javax.portlet.name=" + SayHelloPortletKeys.SAYHELLO,
		"javax.portlet.resource-bundle=content.Language",
		"javax.portlet.security-role-ref=power-user,user"
	},
	service = Portlet.class
)
public class SayHelloPortlet extends MVCPortlet {
	
	@Override
	public void doView(RenderRequest renderRequest, RenderResponse renderResponse) 
			throws IOException, PortletException {
		
		System.out.println("Object Entry Editor - Inside View");
		
		ThemeDisplay themeDisplay = (ThemeDisplay) renderRequest.getAttribute(WebKeys.THEME_DISPLAY);
		
		// For now, just pass the theme display to the JSP
		// We'll implement the object API calls in the JSP where we have more flexibility
		renderRequest.setAttribute("themeDisplay", themeDisplay);
		
		// Pass any parameters to the JSP
		String objectDefinitionName = ParamUtil.getString(renderRequest, "objectDefinitionName");
		long objectEntryId = ParamUtil.getLong(renderRequest, "objectEntryId");
		
		renderRequest.setAttribute("objectDefinitionName", objectDefinitionName);
		renderRequest.setAttribute("objectEntryId", objectEntryId);
		
		_log.info("Object Entry Editor - objectDefinitionName: " + objectDefinitionName + ", objectEntryId: " + objectEntryId);
		
		super.doView(renderRequest, renderResponse);
	}
	
	private static final Log _log = LogFactoryUtil.getLog(SayHelloPortlet.class);
}
