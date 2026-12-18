/*
 * Teragrep SSLContextProvider for Java on Microsoft Azure
 * Copyright (C) 2026 Suomen Kanuuna Oy
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 *
 *
 * Additional permission under GNU Affero General Public License version 3
 * section 7
 *
 * If you modify this Program, or any covered work, by linking or combining it
 * with other code, such other code is not for that reason alone subject to any
 * of the requirements of the GNU Affero GPL version 3 as long as this Program
 * is the same Program as licensed from Suomen Kanuuna Oy without any additional
 * modifications.

 * The licensors reserve the right to revoke any or all additional
 * permissions granted under this section, with immediate effect
 * upon written notice to the affected licensee.
 *
 * Upon such revocation, the affected licensee shall retain all
 * rights granted under the GNU Affero General Public License
 * version 3, without the benefit of the revoked additional permissions.

 * Supplemented terms under GNU Affero General Public License version 3
 * section 7
 *
 * Origin of the software must be attributed to Suomen Kanuuna Oy. Any modified
 * versions must be marked as "Modified version of" The Program.
 *
 * Names of the licensors and authors may not be used for publicity purposes.
 *
 * No rights are granted for use of trade names, trademarks, or service marks
 * which are in The Program if any.
 *
 * Licensee must indemnify licensors and authors for any liability that these
 * contractual assumptions impose on licensors and authors.
 *
 * To the extent this program is licensed as part of the Commercial versions of
 * Teragrep, the applicable Commercial License may apply to this file if you as
 * a licensee so wish it.
 */
package com.teragrep.ats_01;

import com.teragrep.cnf_01.EnvironmentConfiguration;
import com.teragrep.cnf_01.PropertiesConfiguration;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StackedConfiguration implements Configuration {

    private final Map<String, String> stackedConf;

    public StackedConfiguration() {
        this.stackedConf = Stream
                .concat(
                        new EnvironmentConfiguration().asMap().entrySet().stream(),
                        new PropertiesConfiguration().asMap().entrySet().stream()
                )
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (envValue, propsValue) -> propsValue));
    }

    @Override
    public String keyVaultUri() {
        //KeyVaultLoadStoreParameter expects nulls for values that aren't configured
        return stackedConf.get("keyVaultUri");
    }

    @Override
    public String tenantId() {
        //KeyVaultLoadStoreParameter expects nulls for values that aren't configured
        return stackedConf.get("tenantId");
    }

    @Override
    public String clientId() {
        //KeyVaultLoadStoreParameter expects nulls for values that aren't configured
        return stackedConf.get("clientId");
    }

    @Override
    public String clientSecret() {
        //KeyVaultLoadStoreParameter expects nulls for values that aren't configured
        return stackedConf.get("clientSecret");
    }

    @Override
    public String managedIdentity() {
        //KeyVaultLoadStoreParameter expects nulls for values that aren't configured
        return stackedConf.get("managedIdentity");
    }

    @Override
    public String protocol() {
        //Defaults to "TLSv1.3" if not configured.
        return stackedConf.getOrDefault("protocol", "TLSv1.3");
    }
}
