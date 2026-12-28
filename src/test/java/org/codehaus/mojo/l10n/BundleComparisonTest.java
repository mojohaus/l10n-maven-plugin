package org.codehaus.mojo.l10n;

/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

import java.util.Arrays;
import java.util.Collections;
import java.util.Properties;

import org.codehaus.mojo.l10n.L10NStatusReport.BundleComparison;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BundleComparisonTest {
    @Test
    void countsOnlyChangedDefaultKeysAsTranslated() {
        Properties defaults = new Properties();
        defaults.setProperty("z", "Missing");
        defaults.setProperty("a", "Missing");
        defaults.setProperty("same", "Same");
        defaults.setProperty("changed", "Hello");
        Properties localized = new Properties();
        localized.setProperty("same", "Same");
        localized.setProperty("changed", "Hallo");
        localized.setProperty("extra", "Extra");

        BundleComparison comparison = new BundleComparison(defaults, localized);

        assertEquals(Arrays.asList("a", "z"), comparison.missing);
        assertEquals(Collections.singletonList("extra"), comparison.additional);
        assertEquals(Collections.singletonMap("same", "Same"), comparison.nonTranslated);
        assertEquals(1, comparison.translated);
    }

    @Test
    void emptyLocaleLeavesEveryDefaultKeyMissing() {
        Properties defaults = new Properties();
        defaults.setProperty("message", "Hello");
        BundleComparison comparison = new BundleComparison(defaults, new Properties());

        assertEquals(Collections.singletonList("message"), comparison.missing);
        assertTrue(comparison.additional.isEmpty());
        assertTrue(comparison.nonTranslated.isEmpty());
        assertEquals(0, comparison.translated);
    }
}
