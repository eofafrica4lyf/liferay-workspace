/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.emmanuel.book.service.service.impl;

import com.emmanuel.book.service.service.base.BookServiceBaseImpl;

import com.liferay.portal.aop.AopService;

import org.osgi.service.component.annotations.Component;

/**
 * @author Brian Wing Shun Chan
 */
@Component(
	property = {
		"json.web.service.context.name=book",
		"json.web.service.context.path=Book"
	},
	service = AopService.class
)
public class BookServiceImpl extends BookServiceBaseImpl implements AopService {
}