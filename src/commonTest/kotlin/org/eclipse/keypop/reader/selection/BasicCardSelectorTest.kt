/* **************************************************************************************
 * Copyright (c) 2026 Calypso Networks Association https://calypsonet.org/
 *
 * See the NOTICE file(s) distributed with this work for additional information
 * regarding copyright ownership.
 *
 * This program and the accompanying materials are made available under the terms of the
 * MIT License which is available at https://opensource.org/licenses/MIT
 *
 * SPDX-License-Identifier: MIT
 ************************************************************************************** */
package org.eclipse.keypop.reader.selection

import kotlin.test.Test
import kotlin.test.assertNull

/**
 * The default values are normative: the specification states them in the Default column of the
 * type, and an application that omits a filter relies on them.
 */
internal class BasicCardSelectorTest {

  @Test
  fun appliesTheDefaultsOfTheSpecification() {
    val selector = BasicCardSelector()
    assertNull(selector.cardType)
    assertNull(selector.powerOnDataRegex)
  }
}
