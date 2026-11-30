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

import org.eclipse.keypop.reader.CardCommunicationException
import org.eclipse.keypop.reader.CardReader
import org.eclipse.keypop.reader.InvalidCardResponseException
import org.eclipse.keypop.reader.ObservableCardReader
import org.eclipse.keypop.reader.ReaderCommunicationException
import org.eclipse.keypop.reader.selection.spi.BasicCardSelectionExtension

/**
 * [Normative definition -- Terminal Reader API 3.0, Single Card Selection
 * Manager](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_SingleCardSelectionManager)
 *
 * @since 3.0.0
 */
public interface SingleCardSelectionManager : CardSelectionManager<SingleCardSelectionManager> {
  /** @since 3.0.0 */
  public fun prepareBasicSelectionCase(
      selectionCaseId: Int,
      cardSelector: BasicCardSelector,
      cardSelectionExtension: BasicCardSelectionExtension
  ): SingleCardSelectionManager

  /**
   * @throws CardCommunicationException
   * @throws InvalidCardResponseException
   * @throws ReaderCommunicationException
   * @since 3.0.0
   */
  @Throws(
      CardCommunicationException::class,
      InvalidCardResponseException::class,
      ReaderCommunicationException::class)
  public fun processCardSelectionScenario(reader: CardReader): SingleCardSelectionResult

  /** @since 3.0.0 */
  public fun scheduleCardSelectionScenario(
      observableCardReader: ObservableCardReader,
      cardPresenceNotificationPolicy: CardPresenceNotificationPolicy
  )

  /**
   * @throws InvalidCardResponseException
   * @since 3.0.0
   */
  @Throws(InvalidCardResponseException::class)
  public fun parseScheduledCardSelectionsResponse(
      scheduledCardSelectionsResponse: ScheduledCardSelectionsResponse
  ): SingleCardSelectionResult

  /**
   * @throws InvalidCardResponseException
   * @since 3.0.0
   */
  @Throws(InvalidCardResponseException::class)
  public fun importProcessedCardSelectionScenario(
      processedCardSelectionScenario: String
  ): SingleCardSelectionResult
}
