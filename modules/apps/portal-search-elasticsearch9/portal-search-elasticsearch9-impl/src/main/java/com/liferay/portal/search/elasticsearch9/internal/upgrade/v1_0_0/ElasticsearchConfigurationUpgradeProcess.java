/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.liferay.portal.search.elasticsearch9.internal.upgrade.v1_0_0;

import com.liferay.portal.configuration.persistence.upgrade.ConfigurationUpgradeStepFactory;
import com.liferay.portal.kernel.upgrade.UpgradeProcess;
import com.liferay.portal.kernel.upgrade.UpgradeStep;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.search.elasticsearch9.configuration.DeepPaginationConfiguration;
import com.liferay.portal.search.elasticsearch9.configuration.ElasticsearchConfiguration;
import com.liferay.portal.search.elasticsearch9.configuration.ElasticsearchConnectionConfiguration;
import com.liferay.portal.search.elasticsearch9.internal.search.engine.adapter.document.configuration.BulkDocumentRequestRetryConfiguration;

/**
 * @author Bryan Engler
 */
public class ElasticsearchConfigurationUpgradeProcess extends UpgradeProcess {

	public ElasticsearchConfigurationUpgradeProcess(
		ConfigurationUpgradeStepFactory configurationUpgradeStepFactory) {

		_configurationUpgradeStepFactory = configurationUpgradeStepFactory;
	}

	@Override
	protected void doUpgrade() throws Exception {
		for (String className : _CLASS_NAMES) {
			UpgradeStep upgradeStep =
				_configurationUpgradeStepFactory.createUpgradeStep(
					StringUtil.replace(
						className, ".elasticsearch9.", ".elasticsearch8."),
					className);

			upgradeStep.upgrade();
		}
	}

	private static final String[] _CLASS_NAMES = {
		BulkDocumentRequestRetryConfiguration.class.getName(),
		DeepPaginationConfiguration.class.getName(),
		ElasticsearchConfiguration.class.getName(),
		ElasticsearchConnectionConfiguration.class.getName()
	};

	private final ConfigurationUpgradeStepFactory
		_configurationUpgradeStepFactory;

}