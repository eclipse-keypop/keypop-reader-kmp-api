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
import org.eclipse.keypop.reader.ReaderCommunicationException

/**
 * [Normative definition -- Terminal Reader API 3.0, Multichannel Card Selection
 * Manager](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_MultichannelCardSelectionManager)
 *
 * @since 3.0.0
 */
public interface MultichannelCardSelectionManager :
    CardSelectionManager<MultichannelCardSelectionManager> {
  /**
   * [Normative definition -- Terminal Reader API 3.0, Process Card Selection
   * Scenario](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_MultichannelCardSelectionManager_processCardSelectionScenario)
   *
   * @throws CardCommunicationException
   * @throws InvalidCardResponseException
   * @throws ReaderCommunicationException
   * @since 3.0.0
   */
  @Throws(
      CardCommunicationException::class,
      InvalidCardResponseException::class,
      ReaderCommunicationException::class)
  public fun processCardSelectionScenario(
      reader: CardReader,
      channelSelectionPolicy: ChannelSelectionPolicy
  ): MultichannelCardSelectionResult

  /**
   * [Normative definition -- Terminal Reader API 3.0, Import Processed Card Selection
   * Scenario](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_MultichannelCardSelectionManager_importProcessedCardSelectionScenario)
   *
   * @throws InvalidCardResponseException
   * @since 3.0.0
   */
  @Throws(InvalidCardResponseException::class)
  public fun importProcessedCardSelectionScenario(
      processedCardSelectionScenario: String
  ): MultichannelCardSelectionResult
}
