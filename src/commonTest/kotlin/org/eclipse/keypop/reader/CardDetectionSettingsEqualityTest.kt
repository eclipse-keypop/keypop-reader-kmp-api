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
package org.eclipse.keypop.reader

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

/**
 * The equality is declared by hand because of the [ByteArray] property; these cases are exactly
 * what the generated one would get wrong.
 */
internal class CardDetectionSettingsEqualityTest {

  @Test
  fun comparesTheContentOfTheEcpFrame() {
    val one = CardDetectionSettings(ecpFrame = byteArrayOf(6, 7))
    val another = CardDetectionSettings(ecpFrame = byteArrayOf(6, 7))
    assertEquals(one, another)
    assertEquals(one.hashCode(), another.hashCode())
  }

  @Test
  fun separatesDifferentEcpFrames() {
    assertNotEquals(
        CardDetectionSettings(ecpFrame = byteArrayOf(6, 7)),
        CardDetectionSettings(ecpFrame = byteArrayOf(6, 8)))
    assertNotEquals(CardDetectionSettings(ecpFrame = byteArrayOf(6)), CardDetectionSettings())
  }

  @Test
  fun printsTheEcpFrameInHexadecimal() {
    val rendered = CardDetectionSettings(ecpFrame = byteArrayOf(106, 1, 0, 0)).toString()
    assertTrue(rendered.contains("ecpFrame=6A010000"), rendered)
  }
}
