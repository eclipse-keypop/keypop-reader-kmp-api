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

import kotlin.jvm.JvmOverloads
import org.eclipse.keypop.reader.definitions.CardType

/**
 * [Normative definition -- Terminal Reader API 3.0, ISO Card
 * Selector](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_IsoCardSelector)
 *
 * @since 3.0.0
 */
public data class IsoCardSelector
@JvmOverloads
constructor(
    /**
     * [Normative definition -- Terminal Reader API 3.0, ISO Card Selector, row
     * `dfName`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_IsoCardSelector)
     *
     * @since 3.0.0
     */
    val dfName: ByteArray? = null,
    /**
     * [Normative definition -- Terminal Reader API 3.0, ISO Card Selector, row
     * `cardType`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_IsoCardSelector)
     *
     * @since 3.0.0
     */
    val cardType: CardType? = null,
    /**
     * [Normative definition -- Terminal Reader API 3.0, ISO Card Selector, row
     * `powerOnDataRegex`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_IsoCardSelector)
     *
     * @since 3.0.0
     */
    val powerOnDataRegex: String? = null,
    /**
     * [Normative definition -- Terminal Reader API 3.0, ISO Card Selector, row
     * `fileOccurrence`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_IsoCardSelector)
     *
     * @since 3.0.0
     */
    val fileOccurrence: FileOccurrence = FileOccurrence.FIRST,
    /**
     * [Normative definition -- Terminal Reader API 3.0, ISO Card Selector, row
     * `fileControlInformation`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_IsoCardSelector)
     *
     * @since 3.0.0
     */
    val fileControlInformation: FileControlInformation = FileControlInformation.FCI
) : CardSelector {

  /**
   * Declared explicitly because of the [ByteArray] property: the equality a data class generates
   * compares arrays by identity, so two instances carrying the same bytes would not be equal.
   * Compared here on the contents of the array.
   *
   * @since 3.0.0
   */
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (other !is IsoCardSelector) return false
    return (dfName?.contentEquals(other.dfName) ?: (other.dfName == null)) &&
        cardType == other.cardType &&
        powerOnDataRegex == other.powerOnDataRegex &&
        fileOccurrence == other.fileOccurrence &&
        fileControlInformation == other.fileControlInformation
  }

  /** @since 3.0.0 */
  override fun hashCode(): Int {
    var result = dfName?.contentHashCode() ?: 0
    result = 31 * result + (cardType?.hashCode() ?: 0)
    result = 31 * result + (powerOnDataRegex?.hashCode() ?: 0)
    result = 31 * result + fileOccurrence.hashCode()
    result = 31 * result + fileControlInformation.hashCode()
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
      "IsoCardSelector(dfName=${dfName?.toHexString(HexFormat.UpperCase)}, " +
          "cardType=$cardType, powerOnDataRegex=$powerOnDataRegex, " +
          "fileOccurrence=$fileOccurrence, fileControlInformation=$fileControlInformation)"
}
