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
package org.eclipse.keypop.reader.spi

import org.eclipse.keypop.reader.CardReaderEvent

/**
 * [Normative definition -- Terminal Reader API 3.0, Card Reader Event
 * Handler](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_CardReaderEventHandler)
 *
 * @since 3.0.0
 */
public interface CardReaderEventHandler {
  /**
   * [Normative definition -- Terminal Reader API 3.0, On Reader
   * Event](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_CardReaderEventHandler_onReaderEvent)
   *
   * @since 3.0.0
   */
  public fun onReaderEvent(cardReaderEvent: CardReaderEvent)

  /**
   * [Normative definition -- Terminal Reader API 3.0, On Reader
   * Error](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_CardReaderEventHandler_onReaderError)
   *
   * @since 3.0.0
   */
  public fun onReaderError(context: String, readerName: String, error: Any)
}
