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
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

/**
 * The equality is declared by hand because of the [ByteArray] property; these cases are exactly
 * what the generated one would get wrong.
 */
internal class IsoCardSelectorEqualityTest {

  @Test
  fun comparesTheContentOfTheApplicationName() {
    val one = IsoCardSelector(dfName = byteArrayOf(1, 2, 3))
    val another = IsoCardSelector(dfName = byteArrayOf(1, 2, 3))
    assertEquals(one, another)
    assertEquals(one.hashCode(), another.hashCode())
  }

  @Test
  fun separatesDifferentApplicationNames() {
    assertNotEquals(
        IsoCardSelector(dfName = byteArrayOf(1, 2, 3)),
        IsoCardSelector(dfName = byteArrayOf(1, 2, 4)))
    assertNotEquals(IsoCardSelector(dfName = byteArrayOf(1)), IsoCardSelector())
  }

  @Test
  fun printsTheApplicationNameInHexadecimal() {
    val rendered = IsoCardSelector(dfName = byteArrayOf(-96, 0, 0, 4, 4)).toString()
    assertTrue(rendered.contains("dfName=A000000404"), rendered)
  }
}
