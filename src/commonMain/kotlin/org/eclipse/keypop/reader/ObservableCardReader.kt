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

import org.eclipse.keypop.reader.spi.CardReaderEventHandler

/**
 * [Normative definition -- Terminal Reader API 3.0, Observable Card
 * Reader](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_ObservableCardReader)
 *
 * @since 3.0.0
 */
public interface ObservableCardReader : CardReader {
  /**
   * [Normative definition -- Terminal Reader API 3.0, Start Card
   * Detection](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_ObservableCardReader_startCardDetection)
   *
   * @since 3.0.0
   */
  public fun startCardDetection(
      settings: CardDetectionSettings,
      eventHandler: CardReaderEventHandler
  )

  /**
   * [Normative definition -- Terminal Reader API 3.0, Stop Card
   * Detection](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_ObservableCardReader_stopCardDetection)
   *
   * @since 3.0.0
   */
  public fun stopCardDetection()

  /**
   * [Normative definition -- Terminal Reader API 3.0, Clear Scheduled Card Selection
   * Scenario](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_ObservableCardReader_clearScheduledCardSelectionScenario)
   *
   * @since 3.0.0
   */
  public fun clearScheduledCardSelectionScenario()
}
