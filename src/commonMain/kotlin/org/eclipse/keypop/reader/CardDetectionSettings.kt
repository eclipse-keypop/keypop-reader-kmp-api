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

import kotlin.jvm.JvmOverloads
import org.eclipse.keypop.reader.definitions.RfTechnology

/**
 * [Normative definition -- Terminal Reader API 3.0, Card Detection
 * Settings](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_CardDetectionSettings)
 *
 * @since 3.0.0
 */
public data class CardDetectionSettings
@JvmOverloads
constructor(
    /**
     * [Normative definition -- Terminal Reader API 3.0, Card Detection Settings, row
     * `detectionMode`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_CardDetectionSettings)
     *
     * @since 3.0.0
     */
    val detectionMode: DetectionMode = DetectionMode.REPEATING,
    /**
     * [Normative definition -- Terminal Reader API 3.0, Card Detection Settings, row
     * `rfTechnologies`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_CardDetectionSettings)
     *
     * @since 3.0.0
     */
    val rfTechnologies: Set<RfTechnology> = setOf(RfTechnology.ISO_14443_AB),
    /**
     * [Normative definition -- Terminal Reader API 3.0, Card Detection Settings, row
     * `ecpFrame`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_CardDetectionSettings)
     *
     * @since 3.0.0
     */
    val ecpFrame: ByteArray? = null
) {

  /**
   * Declared explicitly because of the [ByteArray] property: the equality a data class generates
   * compares arrays by identity, so two instances carrying the same bytes would not be equal.
   * Compared here on the contents of the array.
   *
   * @since 3.0.0
   */
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (other !is CardDetectionSettings) return false
    return detectionMode == other.detectionMode &&
        rfTechnologies == other.rfTechnologies &&
        (ecpFrame?.contentEquals(other.ecpFrame) ?: (other.ecpFrame == null))
  }

  /** @since 3.0.0 */
  override fun hashCode(): Int {
    var result = detectionMode.hashCode()
    result = 31 * result + rfTechnologies.hashCode()
    result = 31 * result + (ecpFrame?.contentHashCode() ?: 0)
    return result
  }

  /**
   * Declared explicitly for the same reason as [equals]: the generated one would print the identity
   * of the [ByteArray] rather than its contents. Rendered in uppercase hexadecimal, the form in
   * which such a value is read in this domain.
   *
   * @since 3.0.0
   */
  override fun toString(): String =
      "CardDetectionSettings(detectionMode=$detectionMode, rfTechnologies=$rfTechnologies, " +
          "ecpFrame=${ecpFrame?.toHexString(HexFormat.UpperCase)})"
}
