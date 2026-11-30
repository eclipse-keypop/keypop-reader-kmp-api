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
package org.eclipse.keypop.reader.selection.spi

/**
 * [Normative definition -- Terminal Reader API 3.0, ISO Smart
 * Card](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_IsoSmartCard)
 *
 * @since 3.0.0
 */
public interface IsoSmartCard : SmartCard {
  /**
   * [Normative definition -- Terminal Reader API 3.0, Get Select Application
   * Response](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_IsoSmartCard_getSelectApplicationResponse)
   *
   * @since 3.0.0
   */
  public fun getSelectApplicationResponse(): ByteArray?

  /**
   * [Normative definition -- Terminal Reader API 3.0, Is Basic
   * Channel](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_IsoSmartCard_isBasicChannel)
   *
   * @since 3.0.0
   */
  public fun isBasicChannel(): Boolean
}
